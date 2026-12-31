package com.atlas.agent.settings.ui.models

import com.atlas.agent.core.model.ListFailure
import com.atlas.agent.core.model.ListedModel
import com.atlas.agent.core.model.ModelListResult
import com.atlas.agent.settings.BaseUrlUpdate
import com.atlas.agent.settings.Provider
import com.atlas.agent.settings.ProviderHttpHeader
import com.atlas.agent.settings.ProviderConfig
import com.atlas.agent.settings.accountSession
import com.atlas.agent.settings.addProviderKey
import com.atlas.agent.settings.chatGptSession
import com.atlas.agent.settings.configById
import com.atlas.agent.settings.hasKey
import com.atlas.agent.settings.listModels
import com.atlas.agent.settings.rememberModels
import com.atlas.agent.settings.reactivateProviderKeys
import com.atlas.agent.settings.removeProvider
import com.atlas.agent.settings.removeProviderKey
import com.atlas.agent.settings.setProviderNickname
import com.atlas.agent.settings.signOutAccount
import com.atlas.agent.settings.signOutChatGpt
import com.atlas.agent.settings.updateProviderBaseUrl
import com.atlas.agent.settings.updateProviderKey
import com.atlas.agent.settings.setProviderHeaders
import com.atlas.agent.voice.model.VoiceModelRef
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.atlas.agent.chat.ui.isActive

// 模型设置:刷新列表、换 Key、改备注与移除服务商
/** 改这家的备注(见 [com.atlas.agent.settings.Provider.nickname]);空的就是去掉。 */
fun ModelSetupViewModel.renameProvider(providerId: String, nickname: String?) {
    store.setProviderNickname(providerId, nickname)
    sync()
}

fun ModelSetupViewModel.saveProviderHeaders(
    providerId: String, headers: List<ProviderHttpHeader>, onResult: (Boolean) -> Unit,
) {
    scope.launch {
        try {
            withContext(io) { store.setProviderHeaders(providerId, headers) }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            onResult(false)
            return@launch
        }
        refreshJobs.remove(providerId)?.cancel()
        _state.update { ui ->
            snapshot(ui.copy(
                listing = ui.listing - providerId,
                retest = ui.retest.filterKeys { it.first != providerId },
            ))
        }
        onResult(true)
    }
}

/** 就地修改这家的接口地址；改好后取消旧的列表请求并按新地址重新拉取。 */
fun ModelSetupViewModel.updateBaseUrl(providerId: String, baseUrl: String): BaseUrlUpdate {
    val result = store.updateProviderBaseUrl(providerId, baseUrl)
    if (result == BaseUrlUpdate.Updated) {
        refreshJobs.remove(providerId)?.cancel()
        sync()
        refresh(providerId)
    }
    return result
}

/** 重新列一次这个服务商的模型并记下;失败时记下原因。 */
fun ModelSetupViewModel.refresh(providerId: String) {
    val p = store.provider(providerId) ?: return
    if (refreshJobs[providerId]?.isActive == true) return
    _state.update { it.copy(listing = it.listing + (providerId to ListState.Running)) }
    refreshJobs[providerId] = scope.launch {
        val r = listSafely { store.listModels(p) }
        val models: List<ListedModel>? = when (r) {
            is ModelListResult.Ok -> r.models
            is ModelListResult.Failed -> if (r.reason == ListFailure.NotSupported) emptyList() else null
        }
        if (models != null) withContext(io) { store.rememberModels(p.id, models) }
        val after = if (r is ModelListResult.Failed && models == null) ListState.Failed(listMessage(r)) else ListState.Idle
        _state.update { snapshot(it.copy(listing = it.listing + (providerId to after))) }
    }
}

/** 选择页、服务商页打开时:还没记住列表的服务商列一次。 */
fun ModelSetupViewModel.ensureListed() {
    _state.value.providers.filter { it.models == null && _state.value.listing[it.id] == null && listable(it) }.forEach { refresh(it.id) }
}

/** 退出了登录的列不了模型,等再登录。 */
internal fun ModelSetupViewModel.listable(p: Provider) = if (p.signIn != null) store.hasKey(p.id) else when (p.kind) {
    ProviderConfig.Kind.ChatGpt -> store.chatGptSession(p.id)?.signedIn == true
    ProviderConfig.Kind.Xai -> store.accountSession(p.id)?.signedIn == true
    else -> true
}

/**
 * 换 Key,然后用新 Key 重新列一次模型。零宽先去掉;换行和其它放不进请求头的字符不保存、不列模型。
 */
fun ModelSetupViewModel.changeKey(providerId: String, apiKey: String) {
    val k = headerKey(apiKey) ?: return
    if (k.isEmpty()) return
    scope.launch {
        try {
            withContext(io) { store.updateProviderKey(providerId, k) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _state.update { it.copy(listing = it.listing + (providerId to ListState.Failed(listFailureText(e)))) }
            return@launch
        }
        refreshJobs.remove(providerId)?.cancel()
        refresh(providerId)
        sync()
    }
}

fun ModelSetupViewModel.addProviderKey(providerId: String, apiKey: String) {
    val k = headerKey(apiKey) ?: return
    if (k.isEmpty()) return
    scope.launch {
        try {
            withContext(io) { store.addProviderKey(providerId, k) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _state.update { it.copy(listing = it.listing + (providerId to ListState.Failed(listFailureText(e)))) }
            return@launch
        }
        refreshJobs.remove(providerId)?.cancel()
        refresh(providerId)
        sync()
    }
}

fun ModelSetupViewModel.removeProviderKey(providerId: String, keyToRemove: String) {
    scope.launch {
        try {
            withContext(io) { store.removeProviderKey(providerId, keyToRemove) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _state.update { it.copy(listing = it.listing + (providerId to ListState.Failed(listFailureText(e)))) }
            return@launch
        }
        refreshJobs.remove(providerId)?.cancel()
        refresh(providerId)
        sync()
    }
}

/** 让这家被上游拒绝过的 Key 重新参与轮换:不马上发请求,轮到它们时再试;池里的状态变了,界面跟着更新。 */
fun ModelSetupViewModel.reactivateProviderKeys(providerId: String) {
    store.reactivateProviderKeys(providerId)
    sync()
}

/** 删服务商前预览它名下的语音模型能力引用;删除面板靠它说清影响。 */
fun ModelSetupViewModel.providerVoiceUsage(providerId: String): List<com.atlas.agent.voice.model.VoiceModelRef> =
    voiceAccounts?.providerVoiceUsage(providerId) ?: emptyList()

/** 删掉服务商和它的 Key;用着它的用途退回默认,依赖它的语音模型一并清掉。 */
fun ModelSetupViewModel.removeProvider(providerId: String) {
    scope.launch {
        withContext(io) {
            // ChatGPT 的先在服务端注销登录,再删
            when (store.provider(providerId)?.kind) {
                ProviderConfig.Kind.ChatGpt -> store.signOutChatGpt(providerId)
                ProviderConfig.Kind.Xai -> store.signOutAccount(providerId)
                else -> Unit
            }
            // OpenRouter 授权来的 Key 随服务商一起删;OpenRouter 那边的 Key 要用户自己到 Keys 页面删
            store.removeProvider(providerId)
            voiceAccounts?.deleteProviderWithVoiceUsage(providerId) { store.configById(it) != null }
        }
        _state.update { snapshot(it.copy(listing = it.listing - providerId)) }
    }
}
