package com.example.kote_guide

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MapsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_maps)

        val openMapBtn = findViewById<Button>(R.id.openGoogleMapBtn)

        val fortName = intent.getStringExtra("FORT_NAME")

        openMapBtn.setOnClickListener {

            var latitude = ""
            var longitude = ""

            when (fortName) {

                "Chitradurga Fort" -> {
                    latitude = "14.2266"
                    longitude = "76.4000"
                }

                "Bidar Fort" -> {
                    latitude = "17.9104"
                    longitude = "77.5199"
                }

                "Bellary Fort" -> {
                    latitude = "15.1394"
                    longitude = "76.9214"
                }

                "Basavakalyana Fort" -> {
                    latitude = "17.8745"
                    longitude = "76.9497"
                }

                "Gajendragad Fort" -> {
                    latitude = "15.7361"
                    longitude = "75.9697"
                }

                "Gulbarga Fort" -> {
                    latitude = "17.3297"
                    longitude = "76.8343"
                }

                "Kittur Fort" -> {
                    latitude = "15.5950"
                    longitude = "74.8618"
                }

                "Manjarabad Fort" -> {
                    latitude = "12.9496"
                    longitude = "75.7852"
                }

                "Mirjan Fort" -> {
                    latitude = "14.5194"
                    longitude = "74.4256"
                }

                "Mudgal Fort" -> {
                    latitude = "16.0115"
                    longitude = "76.4421"
                }

                "Raichur Fort" -> {
                    latitude = "16.2076"
                    longitude = "77.3463"
                }

                "Savadatti Fort" -> {
                    latitude = "15.7667"
                    longitude = "75.1167"
                }
            }

            val uri = Uri.parse(
                "https://maps.google.com/?q=$latitude,$longitude"
            )

            val intent = Intent(Intent.ACTION_VIEW, uri)

            startActivity(intent)
        }
    }
}