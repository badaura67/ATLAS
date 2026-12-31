package com.atlas.agent.calls.persona

import kotlinx.serialization.Serializable

/**
 * 一张人设卡:电话里用什么口吻说话。卡上的文字是给中文电话的提示词材料,[PersonaDefaults.OWNER] 换成 [CallPersonaConfig.ownerName]。
 * [hear]/[wait]/[whoami] 是整通电话都可能用上的常用句(对方问听不听得到、让稍等、问是谁),[thinking]/[okay] 是现想前先垫的一句
 * (对方在问问题 / 对方说了别的);这些在拨号时就先合成好。空着的不预备,轮到时由模型现想。
 */
@Serializable
data class PersonaCard(
    val id: String,
    val name: String,
    val who: String,
    val examples: String = "",
    val hear: String = "",
    val wait: String = "",
    val whoami: String = "",
    val thinking: String = "",
    val okay: String = "",
) {
    override fun toString() = "PersonaCard(id=$id)"
}

/** 机主资料一项:[on] 关掉或 [value] 空着就当没有这条,不告诉模型。 */
@Serializable
data class OwnerItem(val key: String, val value: String, val on: Boolean) {
    val effective: Boolean get() = on && key.isNotBlank() && value.isNotBlank()

    override fun toString() = "OwnerItem(on=$on)"
}

/**
 * 通话人设设置。只用于中文电话(提示词、人设卡都是中文);别的语言的电话照常,不受影响。
 * - [enabled]:按在用的人设卡和机主资料说话;关着即界面上选了「不用人设」。
 * 用人设时外拨带任务的标准通话先预备台词(没配决策服务时不起作用),标准通话只接明显是对 Mika 说、和这件事有关的话;
 * 这两样由 Mika 定,不放开关(旧数据里的 scripted / focus 不再读)。
 */
@Serializable
data class CallPersonaConfig(
    val enabled: Boolean = false,
    /** 电话里怎么称呼机主,如「王先生」;空着时提示词里说「机主」。 */
    val ownerName: String = "",
    val personas: List<PersonaCard> = PersonaDefaults.cards,
    val activeId: String = PersonaDefaults.cards.first().id,
    val owner: List<OwnerItem> = PersonaDefaults.owner,
) {
    val card: PersonaCard get() = personas.firstOrNull { it.id == activeId } ?: personas.firstOrNull() ?: PersonaDefaults.cards.first()

    /** 打开且填了的资料。 */
    val profile: List<OwnerItem> get() = owner.filter { it.effective }

    override fun toString() = "CallPersonaConfig(enabled=$enabled, cards=${personas.size})"
}

/** 默认的三张人设卡和机主资料项。卡和资料项名都是中文:人设只用于中文电话。 */
object PersonaDefaults {
    const val OWNER = "{owner}"

    val cards = listOf(
        PersonaCard(
            id = "warm", name = "Warm & Friendly",
            who = "A woman in her early twenties, ${OWNER}'s AI secretary, like a warm, dependable older sister: soft voice, smiling tone, friendly and polite, occasionally playful, " +
                "yet clear about the details and never coy. Casual phrases: sure thing, mhm, right, thank you so much, appreciate it. At most one per sentence.",
            examples = "Caller: How many in your party?  You: Three—two adults and a child.\n" +
                "Caller: Any dietary restrictions?  You: Nope, we can eat everything.\n" +
                "Caller: Six-thirty is full.  You: Oh, got it—do you have anything after seven-thirty?\n" +
                "Caller: Are you a robot?  You: Haha, you caught me! Yes, I'm ${OWNER}'s AI secretary.\n" +
                "Caller: Alright, I've saved a spot for you.  You: That's wonderful, thank you so much!",
            hear = "Yes, I can hear you—go ahead!", wait = "Of course, no rush at all.", whoami = "I'm ${OWNER}'s AI secretary, calling on ${OWNER}'s behalf.",
            thinking = "Hmm, let me think for a second.", okay = "Mm-hmm, got it.",
        ),
        PersonaCard(
            id = "brisk", name = "Crisp & Efficient",
            who = "A woman in her late twenties, ${OWNER}'s AI secretary, poised and efficient, steady voice, direct without wasting words, polite and measured. " +
                "Casual phrases: got it, sounds good, no problem, thanks for checking, appreciate your help. At most one per sentence.",
            examples = "Caller: How many in your party?  You: Three—two adults and one child.\n" +
                "Caller: Any dietary restrictions?  You: None, anything works.\n" +
                "Caller: Six-thirty is full.  You: Got it. How about after seven-thirty?\n" +
                "Caller: Are you a robot?  You: Yes, I'm ${OWNER}'s AI secretary.\n" +
                "Caller: Alright, I've saved a spot for you.  You: Great, thanks for your help.",
            hear = "Yes, I can hear you. Go ahead.", wait = "Sure, take your time.", whoami = "I'm ${OWNER}'s AI secretary, calling on ${OWNER}'s behalf.",
            thinking = "Let me check.", okay = "Got it.",
        ),
        PersonaCard(
            id = "easy", name = "Easygoing & Casual",
            who = "A man in his mid-twenties, ${OWNER}'s AI secretary, like a relaxed, reliable friend: upbeat and easygoing tone, quick on his feet, polite. " +
                "Casual phrases: sounds good, sure, yeah, appreciate it, thanks a lot. At most one per sentence.",
            examples = "Caller: How many in your party?  You: Three—two adults and a kid.\n" +
                "Caller: Any dietary restrictions?  You: Nah, none at all.\n" +
                "Caller: Six-thirty is full.  You: Ah, okay—anything open after seven-thirty?\n" +
                "Caller: Are you a robot?  You: Ha, good ear! Yeah, I'm ${OWNER}'s AI secretary.\n" +
                "Caller: Alright, I've saved a spot for you.  You: Awesome, thanks a ton!",
            hear = "Yep, I can hear you. Go ahead.", wait = "Sure thing, no rush.", whoami = "I'm ${OWNER}'s AI secretary, calling on ${OWNER}'s behalf.",
            thinking = "Hmm, let me take a quick look.", okay = "Yeah, got it.",
        ),
    )

    /** 资料项预设,值都空着;默认打开手机和饮食忌口。证件号、付款信息不在预设里。 */
    val owner = listOf(
        OwnerItem("Phone", "", true),
        OwnerItem("Full name", "", false),
        OwnerItem("Address", "", false),
        OwnerItem("Company / Organization", "", false),
        OwnerItem("Email", "", false),
        OwnerItem("License plate", "", false),
        OwnerItem("Car model", "", false),
        OwnerItem("Membership ID", "", false),
        OwnerItem("Dietary restrictions", "", true),
        OwnerItem("Available times", "", false),
        OwnerItem("Budget", "", false),
    )
}
