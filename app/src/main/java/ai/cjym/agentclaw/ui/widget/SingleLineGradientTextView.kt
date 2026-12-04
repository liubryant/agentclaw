package ai.cjym.agentclaw.ui.widget

import android.content.Context
import android.text.TextPaint
import android.util.AttributeSet
import android.util.TypedValue
import androidx.core.widget.TextViewCompat

/** Fits from the original font size on every width measurement, independent of previous height. */
class SingleLineGradientTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : GradientTextView(context, attrs) {
    init {
        TextViewCompat.setAutoSizeTextTypeWithDefaults(this, TextViewCompat.AUTO_SIZE_TEXT_TYPE_NONE)
        maxLines = 1
        setHorizontallyScrolling(false)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val metrics = resources.displayMetrics
        val maximum = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 27f, metrics)
        val minimum = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 10f, metrics)
        val available = MeasureSpec.getSize(widthMeasureSpec) - compoundPaddingLeft - compoundPaddingRight
        val measuringPaint = TextPaint(paint).apply { textSize = maximum }
        val displayText = transformationMethod?.getTransformation(text, this) ?: text
        val fullWidth = measuringPaint.measureText(displayText.toString())
        val size = if (MeasureSpec.getMode(widthMeasureSpec) != MeasureSpec.UNSPECIFIED && available > 0 && fullWidth > 0f) {
            (maximum * (available - 1).coerceAtLeast(1) / fullWidth).coerceIn(minimum, maximum)
        } else maximum
        if (kotlin.math.abs(textSize - size) > 0.1f) setTextSize(TypedValue.COMPLEX_UNIT_PX, size)
        super.onMeasure(widthMeasureSpec, heightMeasureSpec)
    }
}
