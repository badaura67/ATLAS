package com.kora.agent.settings.ui

import com.kora.agent.settings.AccessibilityState
import com.kora.agent.core.device.shell.BuiltinShellStatus
import com.kora.agent.settings.SystemStatus
import org.junit.Assert.assertEquals
import org.junit.Test

/** 设置首页「通知」一行没有自己的页,点了按状态交给系统里对的地方。 */
class NotificationsFixTest {
    private val ok = SystemStatus(34, BuiltinShellStatus.Running, AccessibilityState.On, notificationsAllowed = true)

    @Test fun offAsksForPermission() =
        assertEquals(Fix.AllowNotifications, notificationsFix(ok.copy(notificationsAllowed = false, attentionLowered = true)))

    @Test fun loweredChannelOpensThatChannel() {
        assertEquals(Fix.OpenAttentionChannel, notificationsFix(ok.copy(attentionLowered = true, resultLowered = true)))
        assertEquals(Fix.OpenResultChannel, notificationsFix(ok.copy(resultLowered = true)))
    }

    @Test fun normalOpensSystemNotificationSettings() = assertEquals(Fix.AllowNotifications, notificationsFix(ok))
}
