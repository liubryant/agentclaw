package ai.cjym.agentclaw.ui.placeholder

import ai.cjym.agentclaw.i18n.uiText

import ai.inmo.core_common.ui.activity.BaseBindingActivity
import ai.cjym.agentclaw.databinding.ActivityFeaturePlaceholderBinding

class FeaturePlaceholderActivity :
    BaseBindingActivity<ActivityFeaturePlaceholderBinding>(ActivityFeaturePlaceholderBinding::inflate) {

    override fun initData() = Unit

    override fun initView() {
        binding.titleView.text = intent.getStringExtra(EXTRA_TITLE) ?: uiText(ai.cjym.agentclaw.R.string.ui_feature)
        binding.messageView.text =
            intent.getStringExtra(EXTRA_MESSAGE) ?: uiText(ai.cjym.agentclaw.R.string.ui_this_screen_is_planned_but_not_implemented_yet)
        binding.backButton.setOnClickListener { finish() }
    }

    override fun initEvent() = Unit

    companion object {
        const val EXTRA_TITLE = "title"
        const val EXTRA_MESSAGE = "message"
    }
}
