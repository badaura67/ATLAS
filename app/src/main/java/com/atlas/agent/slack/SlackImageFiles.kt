package com.atlas.agent.slack

import com.atlas.agent.core.workspace.FileNames
import android.content.Context
import com.atlas.agent.channel.ChannelImagePolicy
import com.atlas.agent.channel.PreparedInboundImage
import com.atlas.agent.channel.RemoteImage
import com.atlas.agent.channel.SavedChannelImage
import com.atlas.agent.channel.StoredRemoteImages
import com.atlas.agent.channel.prepareInboundImage
import com.atlas.agent.channel.withInboundExtension
import com.atlas.agent.core.cap.slack.SlackApi
import com.atlas.agent.core.cap.slack.SlackMessage
import com.atlas.agent.core.model.takeWhole
import com.atlas.agent.core.run.ChannelPeer
import com.atlas.agent.core.run.Delivery
import com.atlas.agent.core.workspace.SandboxTree
import com.atlas.agent.core.workspace.WorkspaceFileGate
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
