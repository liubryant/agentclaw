package ai.cjym.agentclaw.pay

import org.json.JSONObject
import ai.cjym.agentclaw.i18n.uiText

data class VipProduct(
    val id: String,
    val name: String,
    val price: String,
    val description: String
) {
    val displayName: String
        get() = when (name) {
            "周度会员" -> uiText(ai.cjym.agentclaw.R.string.ui_weekly_membership)
            "月度会员" -> uiText(ai.cjym.agentclaw.R.string.ui_monthly_membership)
            "年度会员" -> uiText(ai.cjym.agentclaw.R.string.ui_annual_membership)
            else -> name
        }

    val displayDescription: String
        get() = when (description) {
            "畅享全部会员权益" -> uiText(ai.cjym.agentclaw.R.string.ui_enjoy_all_membership_benefits)
            "畅享满血版本会员权益" -> uiText(ai.cjym.agentclaw.R.string.ui_enjoy_full_membership_benefits)
            "畅享满血版本年度会员权益" -> uiText(ai.cjym.agentclaw.R.string.ui_enjoy_a_full_year_of_membership_benefits)
            else -> description
        }

    companion object {
        fun from(json: JSONObject) = VipProduct(
            id = json.optString("id"),
            name = json.optString("name"),
            price = json.optString("price"),
            description = json.optString("description")
        )
    }
}
