package com.reflexview.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val yellow = Color.rgb(255, 212, 0)
    private val dark = Color.rgb(16, 16, 16)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = dark
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(dark)
        }

        val title = TextView(this).apply {
            text = "REFLEX VIEW"
            textSize = 28f
            setTextColor(yellow)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "ANDROID DISPLAY COMPANION"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, 4, 0, 24)
        }
        root.addView(subtitle)

        val status = TextView(this).apply {
            text = "HONOR 200  •  READY"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(18, 18, 18, 18)
            setBackgroundColor(Color.rgb(42, 42, 42))
        }
        root.addView(status)

        addToggle(root, "Display tips", "Show safe Android display recommendations", true)
        addToggle(root, "Gaming profile", "Keep a reminder of your preferred game settings", true)
        addToggle(root, "Low distraction", "Hide this app's extra visual elements", false)

        val note = TextView(this).apply {
            text = "IMPORTANT\nReflex View does not modify PUBG Mobile, its files, camera FOV, or anti-cheat systems. Android apps cannot independently turn a phone into an iPad view inside PUBG."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(18, 18, 18, 18)
            setBackgroundColor(Color.rgb(34, 34, 34))
        }
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.topMargin = 22
        root.addView(note, lp)

        val footer = TextView(this).apply {
            text = "REFLEX VIEW  •  VERSION 1.0"
            textSize = 11f
            setTextColor(yellow)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        root.addView(footer)
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun addToggle(root: LinearLayout, heading: String, description: String, checked: Boolean) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)
            setBackgroundColor(Color.rgb(38, 38, 38))
        }
        val title = TextView(this).apply {
            text = heading
            textSize = 17f
            setTextColor(Color.WHITE)
        }
        box.addView(title)
        val desc = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, 4, 0, 8)
        }
        box.addView(desc)
        val toggle = Switch(this).apply {
            text = "Enabled"
            setTextColor(Color.WHITE)
            isChecked = checked
            buttonTintList = android.content.res.ColorStateList.valueOf(yellow)
        }
        box.addView(toggle)
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.topMargin = 14
        root.addView(box, lp)
    }
}
