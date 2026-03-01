package net.osmand.library.sample

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import net.osmand.plus.activities.MapActivity
import androidx.core.graphics.toColorInt

class MapActivity : MapActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = findViewById<ViewGroup>(android.R.id.content)

        val button = Button(this)
        button.text = "Exit"
        button.setTextColor(Color.WHITE)

        val drawable = GradientDrawable()
        drawable.setColor("#AA000000".toColorInt())
        drawable.cornerRadius = dp(16f)
        button.background = drawable

        button.setPadding(dp(16f).toInt(), dp(8f).toInt(), dp(16f).toInt(), dp(8f).toInt())

        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        )
        params.gravity = Gravity.TOP or Gravity.END
        params.topMargin = dp(20f).toInt()
        params.marginEnd = dp(16f).toInt()

        button.layoutParams = params

        button.setOnClickListener {
            finish()
        }

        root.addView(button)
    }

    private fun dp(value: Float): Float {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value,
            resources.displayMetrics
        )
    }
}
