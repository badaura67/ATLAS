package com.atlas.agent.cap.sandbox

import com.atlas.agent.core.workspace.NioFdSys
import com.atlas.agent.core.workspace.WorkspaceFileGate

/** JVM 测试里的关口(按路径的近似;手机上是 AndroidFdSys.gate)。 */
internal val JVM_GATE = WorkspaceFileGate(NioFdSys)
