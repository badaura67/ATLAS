package com.kora.agent.teach

import com.kora.agent.core.learn.teach.TeachCodec
import com.kora.agent.core.learn.teach.TeachSession
import com.kora.agent.core.learn.teach.TeachSkill
import com.kora.agent.core.learn.teach.TeachTrace
import com.kora.agent.core.workspace.AtomicFiles
import com.kora.agent.core.workspace.runCatchingLogged
import java.io.File

/** 一份示范轨迹，只留合并后的步骤。放弃、拒绝、删除或收下后整个目录删掉。 */
class TeachFiles(dir: File) {
    private val root = File(dir, "teach")
    private val file = File(root, "session.json")

    @Synchronized fun load(): TeachSession? {
        if (!file.isFile) return null
        val text = try {
            file.readText()
        } catch (e: Exception) {
            delete()
            return null
        }
        val session = try {
            TeachCodec.decode(text)
        } catch (e: Exception) {
            delete()
            return null
        }
        if (!TeachSkill.ID.matches(session.id)) {
            delete()
            return null
        }
        val redacted = TeachTrace.redactStored(session)
        if (redacted != session) runCatchingLogged("teach session write") { save(redacted) }
        return redacted
    }

    @Synchronized fun save(session: TeachSession) {
        if (!TeachSkill.ID.matches(session.id)) return
        root.mkdirs()
        AtomicFiles.write(file, TeachCodec.encode(session), durable = false)
    }

    @Synchronized fun delete() {
        root.deleteRecursively()
    }
}
