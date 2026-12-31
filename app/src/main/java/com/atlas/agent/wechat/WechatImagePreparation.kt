package com.atlas.agent.wechat

import com.atlas.agent.channel.PreparedInboundImage
import com.atlas.agent.channel.prepareInboundImage
import com.atlas.agent.core.cap.wechat.WechatDownloadedImage

internal fun prepareWechatImage(image: WechatDownloadedImage): PreparedWechatImage =
    prepareInboundImage(image.bytes, image.extension)
