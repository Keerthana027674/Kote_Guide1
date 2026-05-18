package com.example.kote_guide

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProgressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_progress)

        val progressText = findViewById<TextView>(R.id.progressText)

        val exploredForts = """

✓ Chitradurga Fort Explored

✓ Bidar Fort Explored

✓ Bellary Fort Explored

✓ Gulbarga Fort Explored

✓ Manjarabad Fort Explored

✓ Raichur Fort Explored

✓ Kittur Fort Explored

        """.trimIndent()

        progressText.text = exploredForts
    }
}