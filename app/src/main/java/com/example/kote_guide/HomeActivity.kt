package com.example.kote_guide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        val chitradurgaBtn = findViewById<Button>(R.id.chitradurgaBtn)
        val bidarBtn = findViewById<Button>(R.id.bidarBtn)
        val bellaryBtn = findViewById<Button>(R.id.bellaryBtn)
        val basavakalyanaBtn = findViewById<Button>(R.id.basavakalyanaBtn)
        val gajendragadBtn = findViewById<Button>(R.id.gajendragadBtn)
        val gulbargaBtn = findViewById<Button>(R.id.gulbargaBtn)
        val kitturBtn = findViewById<Button>(R.id.kitturBtn)
        val manjarabadBtn = findViewById<Button>(R.id.manjarabadBtn)
        val mirjanBtn = findViewById<Button>(R.id.mirjanBtn)
        val mudgalBtn = findViewById<Button>(R.id.mudgalBtn)
        val raichurBtn = findViewById<Button>(R.id.raichurBtn)
        val savadattiBtn = findViewById<Button>(R.id.savadattiBtn)
        val progressBtn = findViewById<Button>(R.id.progressBtn)

        chitradurgaBtn.setOnClickListener {
            openFortDetails("Chitradurga Fort")
        }

        bidarBtn.setOnClickListener {
            openFortDetails("Bidar Fort")
        }

        bellaryBtn.setOnClickListener {
            openFortDetails("Bellary Fort")
        }

        basavakalyanaBtn.setOnClickListener {
            openFortDetails("Basavakalyana Fort")
        }

        gajendragadBtn.setOnClickListener {
            openFortDetails("Gajendragad Fort")
        }

        gulbargaBtn.setOnClickListener {
            openFortDetails("Gulbarga Fort")
        }

        kitturBtn.setOnClickListener {
            openFortDetails("Kittur Fort")
        }

        manjarabadBtn.setOnClickListener {
            openFortDetails("Manjarabad Fort")
        }

        mirjanBtn.setOnClickListener {
            openFortDetails("Mirjan Fort")
        }

        mudgalBtn.setOnClickListener {
            openFortDetails("Mudgal Fort")
        }

        raichurBtn.setOnClickListener {
            openFortDetails("Raichur Fort")
        }

        savadattiBtn.setOnClickListener {
            openFortDetails("Savadatti Fort")
        }

        progressBtn.setOnClickListener {

            val intent = Intent(this, ProgressActivity::class.java)

            startActivity(intent)
        }
    }

    private fun openFortDetails(fortName: String) {

        val intent = Intent(this, FortDetailsActivity::class.java)

        intent.putExtra("FORT_NAME", fortName)

        startActivity(intent)
    }
}