package com.example.kote_guide

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChallengeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_challenge)

        val challengeTitle = findViewById<TextView>(R.id.challengeTitle)
        val challengeText = findViewById<TextView>(R.id.challengeText)
        val challengeImage = findViewById<ImageView>(R.id.challengeImage)
        val completeBtn = findViewById<Button>(R.id.completeBtn)

        val fortName = intent.getStringExtra("FORT_NAME")

        challengeTitle.text = fortName

        when (fortName) {

            "Chitradurga Fort" -> {

                challengeText.text =
                    "Tourist Mission:\n\nExplore the massive stone walls and secret pathways of Chitradurga Fort. Observe the famous historical architecture and learn about the bravery of Onake Obavva."

                challengeImage.setImageResource(R.drawable.chitradurga)
            }

            "Bidar Fort" -> {

                challengeText.text =
                    "Tourist Mission:\n\nVisit the beautiful gateways and royal palace area of Bidar Fort. Observe the Indo-Islamic architecture and ancient red stone structures."

                challengeImage.setImageResource(R.drawable.bidar)
            }

            "Gulbarga Fort" -> {

                challengeText.text =
                    "Tourist Mission:\n\nExplore the famous Jama Masjid inside Gulbarga Fort and observe the historical Persian-style architecture."

                challengeImage.setImageResource(R.drawable.gulbarga)
            }

            "Bellary Fort" -> {

                challengeText.text =
                    "Tourist Mission:\n\nClimb to the upper section of Bellary Fort and enjoy the panoramic city view from the rocky hill."

                challengeImage.setImageResource(R.drawable.bellary)
            }

            else -> {

                challengeText.text =
                    "Tourist Mission:\n\nExplore the historical beauty of this fort and learn about Karnataka's rich cultural heritage."

                challengeImage.setImageResource(R.mipmap.ic_launcher)
            }
        }

        completeBtn.text = "MARK AS EXPLORED"

        completeBtn.setOnClickListener {

            Toast.makeText(
                this,
                "Fort Exploration Completed!",
                Toast.LENGTH_LONG
            ).show()

            completeBtn.text = "EXPLORED"

            completeBtn.isEnabled = false
        }
    }
}