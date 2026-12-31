package com.kora.agent.wechat

import com.kora.agent.R
import com.kora.agent.channel.ChannelKeepAliveService

/** 只保活微信长轮询；任务执行仍由 TaskService 管理。启停规则见 [ChannelKeepAliveService]。 */
class WechatService : ChannelKeepAliveService() {
    override val channelId = WechatChannel.ID
    override val notificationId = NOTIFICATION_ID
    override val turnOffAction = ACTION_TURN_OFF
    override val titleRes = R.string.wechat_notif_title
    override val bodyRes = R.string.wechat_notif_body
    override val turnOffRes = R.string.wechat_turn_off

    companion object {
        const val ACTION_TURN_OFF = "com.kora.agent.wechat.TURN_OFF"
        /** 和 [com.kora.agent.mcp.McpService](30_001)、[com.kora.agent.settings.ChatGptSignInService](30_002)的前台通知错开:它们可能同时开着。 */
        internal const val NOTIFICATION_ID = 30_003
    }
}
