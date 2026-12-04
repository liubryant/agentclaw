package ai.cjym.agentclaw.domain.model

import ai.cjym.agentclaw.i18n.uiText

enum class NodeStatus {
    DISABLED, DISCONNECTED, CONNECTING, CHALLENGING, PAIRING, PAIRED, ERROR
}

data class NodeState(
    val status: NodeStatus = NodeStatus.DISABLED,
    val logs: List<String> = emptyList(),
    val errorMessage: String? = null,
    val pairingRequestId: String? = null,
    val gatewayHost: String? = null,
    val gatewayPort: Int? = null,
    val deviceId: String? = null,
    val connectedAt: Long? = null
) {
    val isPaired: Boolean get() = status == NodeStatus.PAIRED
    val isDisabled: Boolean get() = status == NodeStatus.DISABLED
    val isConnecting: Boolean
        get() = status == NodeStatus.CONNECTING || status == NodeStatus.CHALLENGING

    val statusText: String
        get() = when (status) {
            NodeStatus.DISABLED -> uiText(ai.cjym.agentclaw.R.string.ui_disabled_a98e9f)
            NodeStatus.DISCONNECTED -> uiText(ai.cjym.agentclaw.R.string.ui_disconnected)
            NodeStatus.CONNECTING -> uiText(ai.cjym.agentclaw.R.string.ui_connecting)
            NodeStatus.CHALLENGING -> uiText(ai.cjym.agentclaw.R.string.ui_authenticating)
            NodeStatus.PAIRING -> uiText(ai.cjym.agentclaw.R.string.ui_pairing)
            NodeStatus.PAIRED -> uiText(ai.cjym.agentclaw.R.string.ui_paired)
            NodeStatus.ERROR -> uiText(ai.cjym.agentclaw.R.string.ui_error)
        }
}
