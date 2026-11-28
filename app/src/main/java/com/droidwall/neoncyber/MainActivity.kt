package com.droidwall.neoncyber

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Launcher companion activity that opens the Android Live Wallpaper picker
 * pre-selected to CustomWallpaperService.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(64, 64, 64, 64)
            setBackgroundColor(Color.parseColor("#090514"))
        }

        val title = TextView(this).apply {
            text = "Neon Cyber Grid"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Built with DroidWall Studio • Cosmic Particle Nebula"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 64)
        }

        val btnShape = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            intArrayOf(Color.parseColor("#06b6d4"), Color.parseColor("#d946ef"))
        ).apply {
            cornerRadius = 48f
        }

        val applyBtn = Button(this).apply {
            text = "Set Live Wallpaper"
            textSize = 16f
            setTextColor(Color.WHITE)
            background = btnShape
            setPadding(64, 36, 64, 36)
            setOnClickListener {
                val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
                    putExtra(
                        WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                        ComponentName(this@MainActivity, CustomWallpaperService::class.java)
                    )
                }
                startActivity(intent)
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(applyBtn)
        setContentView(root)
    }
}