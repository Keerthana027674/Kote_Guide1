package com.example.kote_guide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FortDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_fort_details)

        val fortTitle = findViewById<TextView>(R.id.fortTitle)
        val fortDescription = findViewById<TextView>(R.id.fortDescription)
        val fortImage = findViewById<ImageView>(R.id.fortImage)

        val mapBtn = findViewById<Button>(R.id.mapBtn)
        val audioBtn = findViewById<Button>(R.id.audioBtn)
        val challengeBtn = findViewById<Button>(R.id.challengeBtn)

        val fortName = intent.getStringExtra("FORT_NAME")

        fortTitle.text = fortName

        when (fortName) {

            "Basavakalyana Fort" -> {

                fortDescription.text =
                    "Basavakalyana Fort is located in Bidar district of Karnataka and is historically important as the capital of the Western Chalukyas. The fort contains ancient temples, underground chambers, and strong stone architecture."

                fortImage.setImageResource(R.drawable.basavakalyan)
            }

            "Bellary Fort" -> {

                fortDescription.text =
                    "Bellary Fort is a historic hill fort located in Ballari district. Built on top of a rocky hill, the fort provides beautiful panoramic views of the city and reflects military architecture."

                fortImage.setImageResource(R.drawable.bellary)
            }

            "Bidar Fort" -> {

                fortDescription.text =
                    "Bidar Fort is one of the most important forts of Karnataka and was built by the Bahmani Sultanate. The fort is famous for its Indo-Islamic architecture and massive red stone walls."

                fortImage.setImageResource(R.drawable.bidar)
            }

            "Chitradurga Fort" -> {

                fortDescription.text =
                    "Chitradurga Fort is one of the most famous historical forts in Karnataka. Built across rocky hills, the fort is known for its massive stone walls, secret passages, and the story of Onake Obavva."

                fortImage.setImageResource(R.drawable.chitradurga)
            }

            "Gajendragad Fort" -> {

                fortDescription.text =
                    "Gajendragad Fort is a historic hill fort located in Gadag district. It offers scenic views and reflects Karnataka's regional history."

                fortImage.setImageResource(R.drawable.gajendragad)
            }

            "Gulbarga Fort" -> {

                fortDescription.text =
                    "Gulbarga Fort contains ancient mosques, domes, and strong defensive walls. It is known for Islamic architecture from the Bahmani period."

                fortImage.setImageResource(R.drawable.gulbarga)
            }

            "Kittur Fort" -> {

                fortDescription.text =
                    "Kittur Fort is associated with Rani Chennamma, one of India's earliest freedom fighters against British rule."

                fortImage.setImageResource(R.drawable.kittur)
            }

            "Manjarabad Fort" -> {

                fortDescription.text =
                    "Manjarabad Fort is a unique star-shaped fort built by Tipu Sultan near Sakleshpur and surrounded by green hills."

                fortImage.setImageResource(R.drawable.manjarabad)
            }

            "Mirjan Fort" -> {

                fortDescription.text =
                    "Mirjan Fort is surrounded by greenery and is known for peaceful surroundings, watch towers, and historical trade importance."

                fortImage.setImageResource(R.drawable.mirjan)
            }

            "Mudgal Fort" -> {

                fortDescription.text =
                    "Mudgal Fort is famous for medieval military architecture, ancient walls, and historical significance in South Indian battles."

                fortImage.setImageResource(R.drawable.mudgal)
            }

            "Raichur Fort" -> {

                fortDescription.text =
                    "Raichur Fort played an important role in historical battles between Vijayanagara rulers and Bahmani Sultanate forces."

                fortImage.setImageResource(R.drawable.raichur)
            }

            "Savadatti Fort" -> {

                fortDescription.text =
                    "Savadatti Fort is known for regional Karnataka history and nearby temples that attract visitors and pilgrims."

                fortImage.setImageResource(R.drawable.savadatti)
            }

            else -> {

                fortDescription.text =
                    "This fort is an important historical monument in Karnataka."

                fortImage.setImageResource(R.mipmap.ic_launcher)
            }
        }

        mapBtn.setOnClickListener {

            val intent = Intent(this, MapsActivity::class.java)

            intent.putExtra("FORT_NAME", fortName)

            startActivity(intent)
        }

        audioBtn.setOnClickListener {

            val intent = Intent(this, AudioStoryActivity::class.java)

            intent.putExtra("FORT_NAME", fortName)

            startActivity(intent)
        }

        challengeBtn.setOnClickListener {

            val intent = Intent(this, ChallengeActivity::class.java)

            intent.putExtra("FORT_NAME", fortName)

            startActivity(intent)
        }
    }
}