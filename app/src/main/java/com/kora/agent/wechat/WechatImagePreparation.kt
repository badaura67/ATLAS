package com.kora.agent.wechat

import com.kora.agent.channel.PreparedInboundImage
import com.kora.agent.channel.prepareInboundImage
import com.kora.agent.core.cap.wechat.WechatDownloadedImage

internal fun prepareWechatImage(image: WechatDownloadedImage): PreparedWechatImage =
    prepareInboundImage(image.bytes, image.extension)
