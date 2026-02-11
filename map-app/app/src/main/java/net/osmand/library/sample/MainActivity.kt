package net.osmand.library.sample

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.widget.Toolbar
import net.osmand.plus.OsmandApplication
import net.osmand.plus.activities.OsmandActionBarActivity
import net.osmand.plus.helpers.AndroidUiHelper
import net.osmand.plus.utils.AndroidUtils
import net.osmand.plus.utils.InsetTarget
import net.osmand.plus.utils.InsetsUtils
import net.osmand.plus.utils.InsetsUtils.InsetSide.*

class MainActivity : OsmandActionBarActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        toolbar.title = getString(R.string.app_name)

        val app = application as OsmandApplication

        findViewById<View>(R.id.download_maps_button).setOnClickListener {
            val intent = Intent(
                this@MainActivity,
                app.appCustomization.downloadActivity
            )
            startActivity(intent)
        }

        findViewById<View>(R.id.full_map_button).setOnClickListener {
            val intent = Intent(this@MainActivity, MapActivity::class.java)
            startActivity(intent)
        }
    }

    override fun updateStatusBarColor() {
        val color = AndroidUtils.getColorFromAttr(this, android.R.attr.colorPrimary)
        if (color != -1) {
            AndroidUiHelper.setStatusBarColor(this, color)
        }
    }

    override fun onContentChanged() {
        super.onContentChanged()

        val root: View = findViewById(R.id.root)

        val builder = InsetTarget.builder(root)
            .portraitSides(BOTTOM, TOP)
            .landscapeSides(TOP, RIGHT, LEFT)

        InsetsUtils.setWindowInsetsListener(
            root,
            { view, insets ->
                InsetsUtils.applyPadding(view, insets, builder.build())
            },
            true
        )
    }
}
