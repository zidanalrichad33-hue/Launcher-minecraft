package com.levi.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.content.Context

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(16, 16, 26)
    private val purpleColor = Color.rgb(139, 92, 246)
    private val whiteColor = Color.WHITE

    private lateinit var nicknameInput: EditText

    private val preferences by lazy {
        getSharedPreferences("levi_settings", Context.MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createInterface()
    }

    private fun createInterface() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(backgroundColor)
        }

        val title = TextView(this).apply {
            text = "LEVI LAUNCHER"
            textSize = 30f
            setTextColor(purpleColor)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(title, matchWidth())

        val subtitle = TextView(this).apply {
            text = "ANDROID 32-BIT EDITION"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(subtitle, matchWidth())

        addSpace(root, 35)

        val profileTitle = TextView(this).apply {
            text = "PLAYER PROFILE"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(whiteColor)
        }

        root.addView(profileTitle, matchWidth())

        addSpace(root, 12)

        nicknameInput = EditText(this).apply {
            hint = "Masukkan nickname"
            textSize = 16f
            setTextColor(whiteColor)
            setHintTextColor(Color.GRAY)
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
            setBackgroundColor(Color.rgb(35, 35, 50))

            setText(
                preferences.getString("nickname", "Player")
            )
        }

        root.addView(
            nicknameInput,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        addSpace(root, 15)

        val saveButton = createButton("SIMPAN NICKNAME")

        saveButton.setOnClickListener {
            val nickname = nicknameInput.text.toString().trim()

            if (nickname.isEmpty()) {
                Toast.makeText(
                    this,
                    "Nickname tidak boleh kosong",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                preferences.edit()
                    .putString("nickname", nickname)
                    .apply()

                Toast.makeText(
                    this,
                    "Nickname berhasil disimpan",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        root.addView(saveButton, matchWidth())

        addSpace(root, 35)

        val gameTitle = TextView(this).apply {
            text = "GAME SETTINGS"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(whiteColor)
        }

        root.addView(gameTitle, matchWidth())

        addSpace(root, 12)

        val ramInfo = TextView(this).apply {
            text = "RAM Configuration\nPengaturan runtime belum tersedia."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(15, 20, 15, 20)
            setBackgroundColor(Color.rgb(35, 35, 50))
        }

        root.addView(ramInfo, matchWidth())

        addSpace(root, 25)

        val launchButton = createButton("LAUNCH")

        launchButton.setOnClickListener {
            Toast.makeText(
                this,
                "Minecraft runtime belum dipasang.",
                Toast.LENGTH_LONG
            ).show()
        }

        root.addView(launchButton, matchWidth())

        addSpace(root, 35)

        val footer = TextView(this).apply {
            text = "LEVI LAUNCHER • VERSION 1.0"
            textSize = 11f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        root.addView(footer, matchWidth())

        setContentView(root)
    }

    private fun createButton(label: String): Button {
        return Button(this).apply {
            text = label
            textSize = 14f
            setTextColor(Color.WHITE)
            setBackgroundColor(purpleColor)
            isAllCaps = false
        }
    }

    private fun matchWidth(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun addSpace(layout: LinearLayout, height: Int) {
        val space = TextView(this)

        layout.addView(
            space,
            LinearLayout.LayoutParams(
                1,
                height
            )
        )
    }
}
