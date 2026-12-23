package com.cart3r.menu

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 9, 13)
    private val panel = Color.rgb(23, 23, 31)
    private val crimson = Color.rgb(255, 51, 79)
    private val muted = Color.rgb(165, 165, 180)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 26, 22, 24)
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { addView(page) }

        val brand = TextView(this).apply {
            text = "CART3R  /  MENU"
            setTextColor(crimson)
            textSize = 25f
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            letterSpacing = 0.08f
        }
        page.addView(brand)
        page.addView(label("QUEST CONTROL PANEL  •  LOCAL SANDBOX", 11f, muted).apply {
            setPadding(0, 7, 0, 22)
        })
        page.addView(section("MOVEMENT LAB"))
        page.addView(info("These switches are local demo settings. They do not modify GILLA or another installed game."))
        addToggle(page, "Flight mode", "Preview a flight setting in your own test project")
        addToggle(page, "Speed boost", "Local movement preset")
        addToggle(page, "Jump boost", "Local movement preset")
        addToggle(page, "Low gravity", "Local physics preset")

        page.addView(section("SANDBOX TOOLS"))
        val duplicate = actionButton("OPEN DUPLICATION SANDBOX") {
            Toast.makeText(this, "Sandbox demo: connect this to your own game's test scene.", Toast.LENGTH_LONG).show()
        }
        page.addView(duplicate)
        page.addView(actionButton("DEVICE DIAGNOSTICS") {
            Toast.makeText(this, "Android ${android.os.Build.VERSION.RELEASE} • API ${android.os.Build.VERSION.SDK_INT}", Toast.LENGTH_LONG).show()
        })
        page.addView(section("STATUS"))
        page.addView(info("Standalone Android interface • No game injection • No anti-cheat bypass"))
        page.addView(label("BUILD 1.0  |  CART3R MENU", 10f, muted).apply {
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 4)
        })
        setContentView(scroll)
    }

    private fun label(textValue: String, size: Float, color: Int) = TextView(this).apply {
        text = textValue; textSize = size; setTextColor(color)
    }

    private fun section(title: String) = TextView(this).apply {
        text = title; textSize = 13f; setTextColor(crimson)
        typeface = Typeface.DEFAULT_BOLD; letterSpacing = 0.12f
        setPadding(0, 20, 0, 10)
    }

    private fun info(message: String) = TextView(this).apply {
        text = message; textSize = 12f; setTextColor(muted)
        setPadding(0, 0, 0, 12)
    }

    private fun addToggle(parent: LinearLayout, title: String, subtitle: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 13, 16, 13)
            setBackgroundColor(panel)
            val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            params.bottomMargin = 9
            layoutParams = params
        }
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val textCol = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f) }
        textCol.addView(label(title, 15f, Color.WHITE).apply { typeface = Typeface.DEFAULT_BOLD })
        textCol.addView(label(subtitle, 11f, muted).apply { setPadding(0, 4, 8, 0) })
        val toggle = Switch(this).apply { text = ""; buttonTintList = android.content.res.ColorStateList.valueOf(crimson) }
        row.addView(textCol); row.addView(toggle)
        card.addView(row)
        parent.addView(card)
    }

    private fun actionButton(caption: String, action: () -> Unit) = Button(this).apply {
        text = caption; setTextColor(Color.WHITE); textSize = 12f
        setBackgroundColor(Color.rgb(120, 20, 39))
        isAllCaps = false
        val p = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        p.bottomMargin = 9
        layoutParams = p
        setOnClickListener { action() }
    }
}
