package ai.cjym.agentclaw.ui.onboarding

import ai.cjym.agentclaw.i18n.uiText

import ai.cjym.agentclaw.domain.model.TerminalExecutionMode
import ai.cjym.agentclaw.domain.model.TerminalSessionSpec
import ai.cjym.agentclaw.ui.terminal.BaseTerminalViewModel
import android.content.Context

class OnboardingViewModel(context: Context) : BaseTerminalViewModel(context) {
    override fun buildSpec(): TerminalSessionSpec {
        return TerminalSessionSpec(
            title = uiText(ai.cjym.agentclaw.R.string.ui_onboarding),
            subtitle = uiText(ai.cjym.agentclaw.R.string.ui_run_openclaw_onboard_and_capture_the_dashboard_token_url),
            command = "printf '=== AgentClaw Onboarding ===\\nSelect loopback (127.0.0.1) when prompted.\\n\\n'; openclaw onboard; printf '\\nOnboarding finished.\\n'",
            mode = TerminalExecutionMode.SHELL,
            completionMarkers = listOf("Onboarding finished.", "successfully onboarded", "setup complete"),
            finishOnExit = true,
            saveDashboardTokenFromOutput = true,
            preamble = "Use this terminal to complete initial provider and binding setup.\n\n"
        )
    }
}
