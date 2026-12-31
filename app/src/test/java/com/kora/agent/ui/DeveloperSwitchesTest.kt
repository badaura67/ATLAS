package com.kora.agent.ui

import org.junit.Rule
import com.kora.agent.i18n.ChineseTexts
import com.kora.agent.core.agent.SpeedFlags
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import com.kora.agent.settings.ui.DeveloperSwitches

class DeveloperSwitchesTest {
    @get:Rule val texts = ChineseTexts()

    /** 已转正的提速不再有开关,实验组只剩还没定下来的直接打开页面。 */
    @Test
    fun onlyUnsettledSwitchesRemain() {
        assertEquals(listOf("deep-links"), DeveloperSwitches.experimental(SpeedFlags.OFF).map { it.id })
    }

    @Test
    fun toggleFlipsItsFlag() {
        val sw = DeveloperSwitches.experimental(SpeedFlags.OFF).single()
        assertFalse(sw.checked)
        assertEquals(SpeedFlags(deepLinks = true), sw.change(true))
        assertTrue(DeveloperSwitches.experimental(SpeedFlags(deepLinks = true)).single().checked)
    }
}
