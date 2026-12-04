package ai.cjym.agentclaw.i18n

import ai.cjym.agentclaw.R
import android.content.Context
import android.content.res.Configuration
import android.os.LocaleList
import android.text.Annotation
import android.text.Spanned
import android.view.LayoutInflater
import androidx.appcompat.view.ContextThemeWrapper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class UiLocalizationTest {
    private fun localized(locale: Locale): Context {
        val app = InstrumentationRegistry.getInstrumentation().targetContext
        val config = Configuration(app.resources.configuration)
        config.setLocales(LocaleList(locale))
        return app.createConfigurationContext(config)
    }

    @Test
    fun extractedUiMessages_haveChineseAndEnglishAndMatchingPlaceholders() {
        val en = localized(Locale.ENGLISH)
        val zh = localized(Locale.SIMPLIFIED_CHINESE)
        val placeholders = Regex("%(?:[0-9]+\\$)?[sdif]")
        val fields = R.string::class.java.fields.filter { it.name.startsWith("ui_") }
        assertTrue("Expected full UI coverage", fields.size >= 250)
        for (field in fields) {
            val id = field.getInt(null)
            val english = en.getString(id)
            val chinese = zh.getString(id)
            assertTrue(field.name, english.isNotBlank() && chinese.isNotBlank())
            assertFalse("Chinese leaked into English: ${field.name}", Regex("[\\p{IsHan}]").containsMatchIn(english))
            assertEquals(field.name, placeholders.findAll(english).map { it.value }.sorted().toList(),
                placeholders.findAll(chinese).map { it.value }.sorted().toList())
            val arguments = placeholders.findAll(english).map { "3" }.toList().toTypedArray()
            if (arguments.isNotEmpty()) {
                en.getString(id, *arguments)
                zh.getString(id, *arguments)
            }
        }
    }

    @Test
    fun loginConsent_keepsBothClickableLegalAnnotationsInBothLanguages() {
        for (locale in listOf(Locale.ENGLISH, Locale.SIMPLIFIED_CHINESE)) {
            val text = localized(locale).getText(R.string.login_agreement_text) as Spanned
            val keys = text.getSpans(0, text.length, Annotation::class.java).map { it.key }.toSet()
            assertEquals(setOf("user_agreement", "privacy_policy"), keys)
        }
    }

    @Test
    fun primaryScreens_inflateInBothLanguages() {
        val layouts = listOf(R.layout.dialog_login, R.layout.activity_vip, R.layout.dialog_vip_upgrade,
            R.layout.fragment_profile, R.layout.fragment_avatar, R.layout.fragment_shell_chat,
            R.layout.item_profile_entry_feedback, R.layout.popup_skill_detail)
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        instrumentation.runOnMainSync {
            for (locale in listOf(Locale.ENGLISH, Locale.SIMPLIFIED_CHINESE)) {
                val themed = ContextThemeWrapper(localized(locale), R.style.Theme_AgentClaw)
                for (layout in layouts) {
                    val view = LayoutInflater.from(themed).inflate(layout, null, false)
                    assertNotNull(view)
                    if (layout in listOf(R.layout.dialog_login, R.layout.activity_vip, R.layout.fragment_profile)) {
                        val width = themed.resources.displayMetrics.widthPixels
                        val height = themed.resources.displayMetrics.heightPixels
                        view.measure(android.view.View.MeasureSpec.makeMeasureSpec(width, android.view.View.MeasureSpec.EXACTLY),
                            android.view.View.MeasureSpec.makeMeasureSpec(height, android.view.View.MeasureSpec.EXACTLY))
                        view.layout(0, 0, width, height)
                        val bitmap = android.graphics.Bitmap.createBitmap(width, height, android.graphics.Bitmap.Config.ARGB_8888)
                        view.draw(android.graphics.Canvas(bitmap))
                        val folder = java.io.File(instrumentation.targetContext.cacheDir, "i18n-previews").apply { mkdirs() }
                        val name = themed.resources.getResourceEntryName(layout)
                        java.io.File(folder, "${name}_${locale.language}.png").outputStream().use {
                            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it)
                        }
                        bitmap.recycle()
                    }
                }
            }
        }
    }
}
