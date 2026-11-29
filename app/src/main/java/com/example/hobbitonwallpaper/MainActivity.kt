package com.example.hobbitonwallpaper

import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#1E352F"))
            setPadding(64, 64, 64, 64)
        }

        val title = TextView(this).apply {
            text = "Hobbiton Paperland"
            textSize = 26f
            setTextColor(Color.parseColor("#F4E3B2"))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Cut-out paper landscape live wallpaper.\nNo account or registration required."
            textSize = 15f
            setTextColor(Color.parseColor("#D8E2DC"))
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 64)
        }

        val setBtn = Button(this).apply {
            text = "Set Live Wallpaper"
            setBackgroundColor(Color.parseColor("#2D6A4F"))
            setTextColor(Color.WHITE)
            setPadding(48, 32, 48, 32)
            setOnClickListener {
                openWallpaperPreview()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(setBtn)
        setContentView(layout)
    }

    private fun openWallpaperPreview() {
        try {
            val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
                putExtra(
                    WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                    ComponentName(this@MainActivity, HobbitWallpaperService::class.java)
                )
            }
            startActivity(intent)
        } catch (e: Exception) {
            startActivity(Intent(WallpaperManager.ACTION_LIVE_WALLPAPER_CHOOSER))
        }
    }
}
