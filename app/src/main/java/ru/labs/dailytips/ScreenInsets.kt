package ru.labs.dailytips

import android.app.Activity
import androidx.annotation.LayoutRes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

fun Activity.setScreen(@LayoutRes layout: Int) {
    WindowCompat.setDecorFitsSystemWindows(window, false)
    setContentView(layout)
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen)) { view, insets ->
        val safe = insets.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        )
        view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
        insets
    }
}
