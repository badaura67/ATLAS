package com.atlas.agent.core.agent

import com.atlas.agent.core.model.ModelError
import com.atlas.agent.core.model.takeWhole
import com.atlas.agent.core.net.ProxyFailure
import com.atlas.agent.core.safety.guard.GuardCode

/**
 * 程序生成的任务失败、停止原因:结构化的码加参数,界面按码取本地化文案(app 的 `localizeTaskFailure`)。
 * core 不替界面选语言;[FailureTexts] 是界面装进来的翻译,没装(命令行评测、单测)时用 [fallback] 的中文。
 * 参数里的服务端原话、模型名、服务商名原样带着,不翻译。
 */
sealed interface FailureCode {
    data class StepLimit(val maxSteps: Int) : FailureCode
    /** 收尾时进度已完成,模型却没给出结果。 */
    data object CloseoutNoResult : FailureCode
    data class NoNewData(val limit: Int) : FailureCode
    data object NoAnswer : FailureCode
    data object ToolCallAsText : FailureCode
    /** 不是 [ModelError] 的模型调用异常;[detail] 是异常原话。 */
    data class ModelException(val detail: String) : FailureCode
    /** 守卫叫停;[code] 是守卫的码(显示它的 wire 名),[why] 是说明。 */
    data class GuardStop(val code: GuardCode, val why: GuardWhy) : FailureCode

    data object ModelAuth : FailureCode
    data object IllegalHeader : FailureCode
    data object QuotaExceeded : FailureCode
    data object ProactiveBudget : FailureCode
    /** [detail] 是服务端原话(已去掉末尾句号),没有为空;[model] 不知道为空。 */
    data class ModelNotFound(val model: String, val detail: String) : FailureCode
    data class ModelNotAvailable(val model: String) : FailureCode
    data class ToolsUnsupported(val model: String) : FailureCode
    data object ContextTooLong : FailureCode
    data object ContentRefused : FailureCode
    data class ReasoningEffortRejected(val detail: String) : FailureCode
    data class ServiceTierRejected(val detail: String) : FailureCode
    data object ModelRateLimited : FailureCode
    data object Network : FailureCode
    data object ProxyUnreachable : FailureCode
    data object ProxyAuthFailed : FailureCode
    /** [detail] 已脱敏、去掉网页;没有可显示的原话为 null。 */
    data class Server(val status: Int, val detail: String?) : FailureCode
    data object StreamCut : FailureCode
    /** [detail] 是解析失败的说明原话,没有为空。 */
    data class BadResponse(val detail: String, val inStream: Boolean) : FailureCode
    data object ChatGptLimitReached : FailureCode
    data class ChatGptNotEligible(val detail: String) : FailureCode
    data class SignInExpired(val account: String) : FailureCode
    data class AccountPlanNotAllowed(val account: String, val detail: String) : FailureCode
    /** 整条备援链都失败:[primary] 是主模型的失败,[trail] 按尝试顺序记每个模型。 */
    data class ChainFailed(val primary: FailureCode, val trail: List<ChainLink>) : FailureCode
    data class GroupUnavailable(val group: String, val detail: String) : FailureCode
    data class GroupExhausted(val group: String, val detail: String) : FailureCode

    /** 运行记录里取消、异常中断的结束说明。 */
    data object Cancelled : FailureCode
    data object Aborted : FailureCode

    companion object {
        /** 模型错误对应的失败码。 */
        fun of(e: ModelError): FailureCode = when (e) {
            is ModelError.Auth -> ModelAuth
            is ModelError.IllegalHeader -> IllegalHeader
            is ModelError.QuotaExceeded -> QuotaExceeded
            is ModelError.ProactiveBudgetExceeded -> ProactiveBudget
            is ModelError.ModelNotFound -> ModelNotFound(e.model, if (e.detail.isEmpty()) "" else quoted(e.detail))
            is ModelError.ModelNotAvailable -> ModelNotAvailable(e.model)
            is ModelError.ToolsUnsupported -> ToolsUnsupported(e.model)
            is ModelError.ContextTooLong -> ContextTooLong
            is ModelError.ContentRefused -> ContentRefused
            is ModelError.ReasoningEffortRejected -> ReasoningEffortRejected(quoted(e.detail))
            is ModelError.ServiceTierRejected -> ServiceTierRejected(if (e.detail.isBlank()) "" else quoted(e.detail))
            is ModelError.RateLimited -> ModelRateLimited
            is ModelError.Network -> Network
            is ModelError.Proxy -> when (e.failure) {
                ProxyFailure.Unreachable -> ProxyUnreachable
                ProxyFailure.AuthFailed -> ProxyAuthFailed
            }
            is ModelError.Server -> Server(e.status, safeServerDetail(e.detail))
            is ModelError.StreamCut -> StreamCut
            is ModelError.BadResponse -> BadResponse(e.detail, e.inStream)
            is ModelError.ChatGptLimitReached -> ChatGptLimitReached
            is ModelError.ChatGptNotEligible -> ChatGptNotEligible(if (e.detail.isEmpty()) "" else quoted(e.detail))
            is ModelError.SignInExpired -> SignInExpired(e.account)
            is ModelError.AccountPlanNotAllowed -> AccountPlanNotAllowed(e.account, if (e.detail.isEmpty()) "" else quoted(e.detail))
            is ModelError.ChainFailed -> ChainFailed(of(e.primary), e.entries.map { (name, err) ->
                ChainLink(name, chainErrorTag(err), err.message.orEmpty().lineSequence().firstOrNull().orEmpty().takeWhole(80))
            })
            is ModelError.GroupUnavailable -> GroupUnavailable(e.group, e.detail)
            is ModelError.GroupExhausted -> GroupExhausted(e.group, e.detail)
        }
    }
}

/** 备援链里的一环:[tag] 是状态码或故障名(如「HTTP 429」「network」),[summary] 是这个错误的一行原话(诊断用)。 */
data class ChainLink(val name: String, val tag: String, val summary: String)

/** 守卫叫停的说明。 */
enum class GuardWhy { NoProgressUnresponsive, NoProgress, Circling, ReadLoop, TooManyFailures, SandboxLoop }

/** 失败码 → 文字。界面启动时装上 [localized](按界面语言取资源);没装时用中文 [fallback]。 */
object FailureTexts {
    @Volatile var localized: ((FailureCode) -> String)? = null

    fun text(code: FailureCode): String = localized?.invoke(code) ?: fallback(code)

    /** 带码的失败结局,说明按当前语言给出。 */
    fun failed(code: FailureCode, kind: FailKind): TaskState.Failed = TaskState.Failed(text(code), kind, code)

    /** 没装界面翻译时的中文说法(命令行评测、单测按它认)。 */
    fun fallback(code: FailureCode): String = when (code) {
        is FailureCode.StepLimit -> "Reached the ${code.maxSteps}-step limit; the task did not finish."
        FailureCode.CloseoutNoResult -> "Task progress is complete, but the model did not provide a result."
        is FailureCode.NoNewData -> "No new data was read for ${code.limit} consecutive attempts; the task stopped."
        FailureCode.NoAnswer -> "The model stopped acting without giving an answer."
        FailureCode.ToolCallAsText -> "The model's tool call was not recognized by the server and was returned as plain text, so it could not run."
        is FailureCode.ModelException -> "Model call failed: ${code.detail}"
        is FailureCode.GuardStop -> "Safely stopped (${code.code.wire}): ${guardWhy(code.why)}."
        FailureCode.ModelAuth -> "The model service rejected the request: invalid API key or insufficient permission. Check your API key and model access in Settings."
        FailureCode.IllegalHeader -> "The API key contains unsupported characters. In Settings › Models, paste only the key itself without extra text, newlines, or emoji."
        FailureCode.QuotaExceeded -> "The model account quota is exhausted. Check your provider balance or plan."
        FailureCode.ProactiveBudget -> "Proactive features have reached today's budget limit. This resets when the local date changes."
        is FailureCode.ModelNotFound -> {
            // 404 不一定是模型名不对(地址不对,或网关、中转服务说的别的情况):有原话时照原话说,不断定模型不存在
            val check = if (code.model.isEmpty()) "Check the model name and Base URL in Settings › Models."
                else "Go to Settings › Models to check the model name (use the full model ID, e.g., gemini-flash-latest for Gemini) or switch to a matching preset."
            when {
                code.detail.isNotEmpty() ->
                    (if (code.model.isEmpty()) "" else "When calling model \"${code.model}\", ") +
                        "the server replied: ${code.detail}. The model name may be wrong, or the service may be temporarily unavailable. $check"
                code.model.isEmpty() -> "Model not found. $check"
                else -> "Model \"${code.model}\" does not exist on this provider. $check"
            }
        }
        is FailureCode.ModelNotAvailable ->
            "This account does not have access to model \"${code.model.ifEmpty { "current model" }}\". Switch models in Settings › Models, or enable it in your provider console."
        is FailureCode.ToolsUnsupported ->
            "Model \"${code.model.ifEmpty { "current model" }}\" does not support tool calling, which ATLAS requires. Choose a model with tool calling in Settings › Models."
        FailureCode.ContextTooLong -> "The conversation exceeds the model's context length. Switch to a model with a larger context window or break the task into smaller steps."
        FailureCode.ContentRefused -> "The model refused to process this content. Rephrase the task or switch models."
        is FailureCode.ReasoningEffortRejected ->
            "The model rejected the selected reasoning effort. Server replied: ${code.detail}. In Settings › Models, change reasoning effort to default or a supported level."
        is FailureCode.ServiceTierRejected ->
            "OpenAI rejected the selected service tier." +
                (if (code.detail.isEmpty()) "" else " Server replied: ${code.detail}.") +
                " Go to Settings › Models › Provider, open this model, and set service tier to default or another supported option."
        FailureCode.ModelRateLimited -> "The model service is rate-limiting requests even after retrying. Try again later or check your account rate limits."
        FailureCode.Network -> "Failed to connect to the model service even after retrying. Check your network and Base URL."
        FailureCode.ProxyUnreachable ->
            "Could not reach the network proxy, or the proxy did not forward the request, even after retrying. Check that the proxy is running and verify the address and port in Settings › Network proxy, or clear it if not needed."
        FailureCode.ProxyAuthFailed -> "The network proxy rejected the username or password (HTTP 407). Check the credentials in the proxy URL under Settings › Network proxy."
        is FailureCode.Server ->
            if (code.detail != null) "Model service error (HTTP ${code.status}: ${code.detail}). Please try again later."
            else "Model service error (HTTP ${code.status}). Please try again later."
        FailureCode.StreamCut ->
            "The upstream connection closed before the model finished replying, even after retrying. This is commonly caused by an unstable network or a short idle timeout on a relay/gateway during long reasoning. Please try again later."
        is FailureCode.BadResponse -> {
            val head = if (code.detail.isEmpty()) "The model returned unparseable content" else "The model returned unparseable content: ${code.detail}"
            if (code.inStream) "$head. This happened during streaming and persisted after retrying, likely due to a temporary relay or provider issue. Try again later or switch models."
            else "$head. Check that the Base URL matches the API type."
        }
        FailureCode.ChatGptLimitReached ->
            "ChatGPT usage limit reached. Try again later. Check usage at ChatGPT Settings › Usage (chatgpt.com/settings/usage); Plus 5-hour limits are shared with other apps signed in with ChatGPT. You can also switch models."
        is FailureCode.ChatGptNotEligible ->
            "This account cannot use ChatGPT quota in other apps (requires Go / Plus / Pro / Business, supported region, and account settings; Business also requires workspace admin approval under External access).${if (code.detail.isEmpty()) "" else " Server message: ${code.detail}."} You can switch to another model."
        is FailureCode.SignInExpired -> "${code.account} sign-in has expired. Sign in again with ${code.account} in Settings › Models."
        is FailureCode.AccountPlanNotAllowed ->
            "Your ${code.account} subscription plan cannot use this API (HTTP 403).${if (code.detail.isEmpty()) "" else " Server message: ${code.detail}."} Use a ${code.account} API key instead, or switch models in Settings › Models."
        is FailureCode.ChainFailed -> {
            // 主消息是主模型最初的错误,后面附整条链每个模型的状态码与一行摘要(MK-1 第 2 批)
            val trail = code.trail.joinToString("; ") { "\"${it.name}\"${it.tag}: ${it.summary}" }
            fallback(code.primary) + " All fallback models were tried and failed: $trail."
        }
        is FailureCode.GroupUnavailable ->
            "Model group \"${code.group}\" has no available models${if (code.detail.isEmpty()) "" else " (${code.detail})"}. Check in Settings › Models that members are enabled and meet the required capabilities, or try again later."
        is FailureCode.GroupExhausted ->
            "All models in group \"${code.group}\" have reached their limits${if (code.detail.isEmpty()) "" else " (${code.detail})"}. Try again later or adjust group settings."
        FailureCode.Cancelled -> "Cancelled"
        FailureCode.Aborted -> "Task aborted unexpectedly"
    }

    private fun guardWhy(why: GuardWhy): String = when (why) {
        GuardWhy.NoProgressUnresponsive -> "Cannot read UI controls on this screen, and taps/swipes produce no change; this app may not respond to ATLAS automation"
        GuardWhy.NoProgress -> "The screen stopped changing after repeated actions"
        GuardWhy.Circling -> "Repeatedly returning to the same few screens with no new progress"
        GuardWhy.ReadLoop -> "The page did not change and repeated reads did not find the needed content"
        GuardWhy.TooManyFailures -> "Actions failed repeatedly"
        GuardWhy.SandboxLoop -> "Repeating the exact same command keeps failing"
    }
}

/** 链失败记录里每个错误的短标签:认得出的写 HTTP 状态码,其余写故障名。 */
private fun chainErrorTag(e: ModelError): String = when (e) {
    is ModelError.Server -> " HTTP ${e.status}"
    is ModelError.RateLimited -> " HTTP 429"
    else -> " ${RetryPolicy.label(e)}"
}

private fun safeServerDetail(raw: String?): String? {
    val trimmed = raw?.trim()?.takeIf { it.isNotEmpty() } ?: return null
    if (trimmed.startsWith("<!", ignoreCase = true) ||
        trimmed.startsWith("<html", ignoreCase = true) ||
        trimmed.startsWith("<head", ignoreCase = true) ||
        trimmed.startsWith("<body", ignoreCase = true)
    ) return null
    val normalized = trimmed.replace(Regex("""\s+"""), " ")
    val masked = com.atlas.agent.core.run.record.Redactor.text(normalized).trim()
    return masked.takeIf { it.isNotEmpty() }?.let(::quoted)
}

/** 引在句中的服务端原话:去掉末尾一个句号(原话自带的),由引它的句子补上自己的句号;省略号(截短的「…」、「...」)不动。 */
private fun quoted(detail: String): String =
    when {
        detail.endsWith("..") -> detail
        detail.endsWith(".") || detail.endsWith("。") -> detail.dropLast(1)
        else -> detail
    }
