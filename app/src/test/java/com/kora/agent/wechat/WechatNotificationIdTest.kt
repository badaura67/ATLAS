package com.kora.agent.wechat

import com.kora.agent.settings.ChatGptSignInService
import org.junit.Assert.assertEquals
import org.junit.Test

class WechatNotificationIdTest {
    /** 同一编号的通知后发的顶掉先发的:能同时开着的前台服务各用各的编号。 */
    @Test fun foregroundServicesUseTheirOwnIds() {
        val ids = mapOf(
            "WechatService" to WechatService.NOTIFICATION_ID,
            "ChatGptSignInService" to ChatGptSignInService.NOTIFICATION_ID,
            "TelegramService" to com.kora.agent.telegram.TelegramService.NOTIFICATION_ID,
            "DiscordService" to com.kora.agent.discord.DiscordService.NOTIFICATION_ID,
            "SlackService" to com.kora.agent.slack.SlackService.NOTIFICATION_ID,
        )
        assertEquals(ids.toString(), ids.size, ids.values.toSet().size)
    }
}
