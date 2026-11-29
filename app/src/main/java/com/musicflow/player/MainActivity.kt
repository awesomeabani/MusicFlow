package com.musicflow.player

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val bgColor = Color.rgb(16, 16, 24)
    private val purple = Color.rgb(139, 92, 246)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(bgColor)
        }

        val title = TextView(this).apply {
            text = "MusicFlow"
            textSize = 32f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Discover your favorite music"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val heading = TextView(this).apply {
            text = "Search YouTube"
            textSize = 21f
            setTextColor(white)
        }

        val searchBox = EditText(this).apply {
            hint = "Enter song or artist name"
            textSize = 16f
            setSingleLine(true)
            setTextColor(white)
            setHintTextColor(Color.GRAY)
            setPadding(16, 14, 16, 14)
            setBackgroundColor(Color.rgb(38, 38, 52))
        }

        val searchButton = Button(this).apply {
            text = "SEARCH SONGS"
            textSize = 15f
            setTextColor(white)
            setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(purple)
            )
        }

        val info = TextView(this).apply {
            text = "Search YouTube and discover music. " +
                "Playback will follow YouTube's official rules."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val footer = TextView(this).apply {
            text = "MusicFlow • Version 1.0"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title, matchWrap())
        root.addView(subtitle, matchWrap())
        addSpace(root, 55)
        root.addView(heading, matchWrap())
        addSpace(root, 12)
        root.addView(
            searchBox,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        addSpace(root, 12)
        root.addView(searchButton, matchWrap())
        addSpace(root, 24)
        root.addView(info, matchWrap())

        val spacer = android.view.View(this)
        root.addView(
            spacer,
            LinearLayout.LayoutParams(1, 0, 1f)
        )

        root.addView(footer, matchWrap())

        searchButton.setOnClickListener {
            val query = searchBox.text.toString().trim()

            if (query.isEmpty()) {
                Toast.makeText(
                    this,
                    "Enter a song name first",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val url = "https://www.youtube.com/results?search_query=" +
                    Uri.encode(query)

                startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(url))
                )
            }
        }

        setContentView(root)
    }

    private fun matchWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun addSpace(root: LinearLayout, height: Int) {
        val space = android.view.View(this)
        root.addView(
            space,
            LinearLayout.LayoutParams(1, height)
        )
    }
}
