package com.atlas.agent.cap.audio

import android.content.Context
import com.atlas.agent.core.model.SavedAudio
import com.atlas.agent.core.workspace.FileNames
import com.atlas.agent.media.MediaStoreWriter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayInputStream

/** 把一段音频存到手机的「音乐/Mika」(见 [MediaStoreWriter])。 */
class AudioExporter(private val context: Context) {
    suspend fun save(bytes: ByteArray, mime: String, name: String): SavedAudio = withContext(Dispatchers.IO) {
        val writer = MediaStoreWriter.music(context)
        val display = FileNames.withExtension(name, audioExtension(mime))
        val uri = writer.copy(ByteArrayInputStream(bytes), display, mime).uri
        val actual = writer.displayName(uri) ?: display
        SavedAudio("${writer.directory}/$actual", uri.toString(), bytes.size.toLong())
    }
}

/** 没有扩展名的音频按 MIME 补一个;认不出的按 wav。 */
internal fun audioExtension(mime: String): String = when (mime.substringAfter('/', "").lowercase()) {
    "mpeg", "mp3" -> "mp3"
    "ogg", "opus" -> "ogg"
    "aac" -> "aac"
    "flac" -> "flac"
    else -> "wav"
}
