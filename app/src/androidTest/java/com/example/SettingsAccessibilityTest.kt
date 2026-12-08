package com.example

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.example.model.ApiKeyStatus
import com.example.model.KeyTestResult
import com.example.model.UserPreferences
import com.example.model.WhisperManagerState
import com.example.ui.screens.SettingsScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4

@RunWith(AndroidJUnit4::class)
class SettingsAccessibilityTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun preferenceSwitchesExposeAccessibleLabelRoleAndCheckedState() {
        composeRule.setContent {
            MaterialTheme {
                SettingsScreen(
                    apiKeyStatus = ApiKeyStatus(),
                    geminiKeyTest = KeyTestResult.Idle,
                    openAiKeyTest = KeyTestResult.Idle,
                    preferences = UserPreferences(),
                    whisperManagerState = WhisperManagerState(),
                    onSaveGeminiKey = {},
                    onClearGeminiKey = {},
                    onToggleUsePersonalGemini = {},
                    onSaveCustomGeminiModel = {},
                    onTestGeminiKey = {},
                    onSaveOpenAiKey = {},
                    onClearOpenAiKey = {},
                    onTestOpenAiKey = {},
                    onDownloadWhisperModel = {},
                    onCancelWhisperDownload = {},
                    onSelectWhisperModel = {},
                    onDeleteWhisperModel = {},
                    onImportWhisperModel = {},
                    onDismissWhisperBanner = {},
                    onSelectTheme = {},
                    onToggleHaptics = {},
                    onToggleAutoCopy = {},
                    onToggleIncludeWritten = {},
                    onSaveGlossary = {}
                )
            }
        }

        val switches = listOf(
            "settings_haptics_switch" to "Haptic Feedback",
            "settings_autocopy_switch" to "Auto-Copy Finished Transcripts",
            "settings_written_auto_switch" to "Generate 書面語 in Single Pass"
        )

        switches.forEach { (tag, label) ->
            val node = composeRule.onNodeWithTag(tag)
            node.assert(
                SemanticsMatcher.expectValue(
                    SemanticsProperties.ContentDescription,
                    listOf(label)
                )
            )
            node.assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Switch))
            node.assertIsOn()
        }
    }
}
