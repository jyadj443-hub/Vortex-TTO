package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportContactTest {
    @Test
    fun officialSupportDetailsMatchApprovedValues() {
        assertEquals("+966 59 703 0263", SupportContact.PHONE_DISPLAY)
        assertEquals("https://wa.me/966597030263", SupportContact.WA_URL)
    }

    @Test
    fun whatsappSupportLabelsTranslatedInAllLanguages() {
        loadUiTexts()
        val ar = I18nCore.CODES.indexOf("ar")
        val en = I18nCore.CODES.indexOf("en")
        assertEquals("للاستفسار أو لتفعيل الاشتراك", I18nCore.translate("Support & Aktivierung", ar))
        assertEquals("Support & Activation", I18nCore.translate("Support & Aktivierung", en))
        assertEquals("دعم واتساب", I18nCore.translate("WhatsApp Support", ar))
        for (li in 1 until I18nCore.CODES.size) {
            val translated = I18nCore.translate("Support & Aktivierung", li)
            assertTrue("Missing translation for index $li", translated.isNotBlank())
            assertNotEquals("Fallback used for index $li", "Support & Aktivierung", translated)
        }
    }
}
