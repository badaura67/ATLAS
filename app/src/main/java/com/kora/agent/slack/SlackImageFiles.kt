package com.kora.agent.slack

import com.kora.agent.core.workspace.FileNames
import android.content.Context
import com.kora.agent.channel.ChannelImagePolicy
import com.kora.agent.channel.PreparedInboundImage
import com.kora.agent.channel.RemoteImage
import com.kora.agent.channel.SavedChannelImage
import com.kora.agent.channel.StoredRemoteImages
import com.kora.agent.channel.prepareInboundImage
import com.kora.agent.channel.withInboundExtension
import com.kora.agent.core.cap.slack.SlackApi
import com.kora.agent.core.cap.slack.SlackMessage
import com.kora.agent.core.model.takeWhole
import com.kora.agent.core.run.ChannelPeer
import com.kora.agent.core.run.Delivery
import com.kora.agent.core.workspace.SandboxTree
import com.kora.agent.core.workspace.WorkspaceFileGate
import java.io.File
import java.io.InputStream

interface SlackImages {
    suspend fun saveIncoming(botToken: String, message: SlackMessage, peer: ChannelPeer, maxBytes: Long): List<SavedSlackImage>
    suspend fun verify(peer: ChannelPeer, image: Delivery.Image): Boolean
    suspend fun read(peer: ChannelPeer, image: Delivery.Image): ByteArray
}

typealias SavedSlackImage = SavedChannelImage

/** Slack 的图是要带 bot token 下载的私有文件,落盘规则走 [StoredRemoteImages]。 */
class StoredSlackImages(
    private val remote: StoredRemoteImages,
    private val download: suspend (String, String, Long) -> ByteArray,
) : SlackImages {
    constructor(
        tempDir: File,
        workspace: (String) -> File,
        gate: WorkspaceFileGate,
        tree: SandboxTree,
        download: suspend (String, String, Long) -> ByteArray,
        maxDownloadBytes: () -> Long,
        room: (String) -> Boolean,
        openExport: (String) -> InputStream?,
        prepare: (ByteArray, String) -> PreparedInboundImage = ::prepareInboundImage,
    ) : this(
        StoredRemoteImages(tempDir, workspace, gate, tree, { _, _ -> error("Slack downloads need a token") },
            maxDownloadBytes, room, openExport, prepare),
        download,
    )

    override suspend fun saveIncoming(botToken: String, message: SlackMessage, peer: ChannelPeer, maxBytes: Long): List<SavedSlackImage> {
        val images = message.files.filter { it.isImage() }.mapIndexed { index, f ->
            // 前缀同样清洗并限长:正常的 Slack file.id 很短,截到 32 字符既保留区分度,又保证整串不超长、不带路径分隔符。
            val prefix = StoredRemoteImages.safeName(f.id.ifBlank { index.toString() }, "file").takeWhole(32)
            val clean = StoredRemoteImages.safeName(f.name, "img.jpg")
            // 只截清洗后的文件名本身,并给唯一前缀留出位置;截断整串会把 file.id 前缀丢掉,导致同名文件相互覆盖。
            val room = (64 - prefix.length - 1).coerceAtLeast(1)
            val url = f.urlPrivateDownload?.takeIf { it.isNotBlank() } ?: f.urlPrivate.orEmpty()
            RemoteImage(url, f.mimetype, f.name) { ext -> "slack_" + withInboundExtension("${prefix}_${FileNames.fit(clean, maxChars = room)}", ext) }
        }
        return remote.saveIncoming(images, peer, maxBytes) { url, limit -> download(botToken, url, limit) }
    }

    override suspend fun verify(peer: ChannelPeer, image: Delivery.Image) = remote.verify(peer, image)
    override suspend fun read(peer: ChannelPeer, image: Delivery.Image) = remote.read(peer, image)
}

internal fun androidSlackImages(context: Context, api: SlackApi, maxDownloadBytes: () -> Long): SlackImages =
    StoredSlackImages(
        StoredRemoteImages.android(context, "slack-images", { _, _ -> error("Slack downloads need a token") }) {
            ChannelImagePolicy.byteLimit(maxDownloadBytes(), SlackApi.MAX_DOWNLOAD_BYTES)
        },
    ) { token, url, limit -> api.downloadPrivateFile(token, url, limit) }
