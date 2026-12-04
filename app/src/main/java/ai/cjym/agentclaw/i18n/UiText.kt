package ai.cjym.agentclaw.i18n

import ai.inmo.core_common.utils.context.AppProvider
import androidx.annotation.StringRes

/** Uses the existing app context and current Android locale for non-View UI messages. */
fun uiText(@StringRes id: Int, vararg args: Any?): String {
    val context = AppProvider.get()
    return if (args.isEmpty()) context.getString(id) else context.getString(id, *args)
}
