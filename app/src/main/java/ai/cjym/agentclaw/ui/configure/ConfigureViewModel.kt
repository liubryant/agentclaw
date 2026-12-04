package ai.cjym.agentclaw.ui.configure

import ai.cjym.agentclaw.i18n.uiText

import ai.cjym.agentclaw.domain.model.TerminalExecutionMode
import ai.cjym.agentclaw.domain.model.TerminalSessionSpec
import ai.cjym.agentclaw.ui.terminal.BaseTerminalViewModel
import android.content.Context

class ConfigureViewModel(context: Context) : BaseTerminalViewModel(context) {
    override fun buildSpec(): TerminalSessionSpec {
        return TerminalSessionSpec(
            title = uiText(ai.cjym.agentclaw.R.string.ui_configure),
            subtitle = uiText(ai.cjym.agentclaw.R.string.ui_run_openclaw_configure_inside_proot),
            command = "printf '=== AgentClaw Configure ===\\n\\n'; openclaw configure; printf '\\nConfiguration finished.\\n'",
            mode = TerminalExecutionMode.SHELL,
            completionMarkers = listOf("Configuration finished."),
            finishOnExit = true,
            preamble = "Use this screen to update OpenClaw gateway configuration.\n\n"
        )
    }
}
