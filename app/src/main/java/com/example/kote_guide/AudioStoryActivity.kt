package com.example.kote_guide

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class AudioStoryActivity : AppCompatActivity() {

    private lateinit var textToSpeech: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_audio_story)

        val storyTitle = findViewById<TextView>(R.id.storyTitle)
        val storyText = findViewById<TextView>(R.id.storyText)
        val playStoryBtn = findViewById<Button>(R.id.playStoryBtn)

        val fortName = intent.getStringExtra("FORT_NAME")

        storyTitle.text = fortName

        var story = ""

        when (fortName) {

            "Chitradurga Fort" -> {
                story =
                    "Chitradurga Fort is one of the most magnificent and historically important forts in Karnataka. Spread across several rocky hills, the fort is famous for its massive stone walls, hidden pathways, watch towers, reservoirs, and ancient temples. The fort was built and expanded by different dynasties including the Nayakas of Chitradurga. One of the most inspiring stories associated with this fort is the bravery of Onake Obavva, a courageous woman who defended the fort against enemy soldiers using a wooden pestle. The fort’s unique architecture, natural rock formations, and scenic surroundings attract thousands of tourists, photographers, and history enthusiasts every year. Chitradurga Fort also reflects advanced defense strategies used during ancient times, with multiple layers of protection and secret routes. Today, the fort stands as a symbol of courage, strength, and Karnataka’s rich cultural heritage."

            }

            "Bidar Fort" -> {
                story =
                    "Bidar Fort is a grand historical monument located in the Bidar district of Karnataka and is considered one of the finest examples of Indo Islamic architecture in South India. Built during the Bahmani Sultanate period, the fort contains royal palaces, mosques, gardens, underground passages, and massive gateways made from beautiful red stone. The walls of the fort showcase detailed carvings and artistic designs that reflect the rich culture and engineering skills of medieval rulers. The fort played a major role in administration and defense during ancient times. Visitors are attracted by its historical importance, architectural beauty, and peaceful atmosphere. Important attractions inside the fort include Rangin Mahal, Takht Mahal, and beautiful Persian-style structures. Bidar Fort remains one of Karnataka’s most valuable heritage sites."

            }

            "Bellary Fort" -> {
                story =
                    "Bellary Fort, located in Ballari district, is a historic hill fort built on top of a giant rocky hill. The fort was strategically designed to provide a strong military advantage and panoramic views of the surrounding region. It was strengthened by rulers such as Hyder Ali and became an important center during historical battles in South India. The fort includes watch towers, ancient gateways, stone pathways, and defensive walls that still remain strong today. Tourists visiting the fort enjoy the scenic beauty, cool breeze, and historical atmosphere. The fort is divided into upper and lower sections and demonstrates excellent military engineering techniques used during ancient times. Bellary Fort represents Karnataka’s military history and architectural excellence."

            }

            "Basavakalyana Fort" -> {
                story =
                    "Basavakalyana Fort is a historically significant fort located in Karnataka and was once the capital of the Western Chalukya dynasty. The fort is famous for its ancient stone architecture, underground chambers, temples, and royal structures. It is also closely associated with Basavanna, the great philosopher and social reformer who promoted equality and social justice through the Lingayat movement. The fort reflects the cultural, political, and spiritual history of Karnataka. Visitors explore the fort to learn about medieval history, architecture, and Karnataka’s rich heritage. Ancient inscriptions and historical remains inside the fort showcase the glory of the Chalukya period."

            }

            "Gajendragad Fort" -> {
                story =
                    "Gajendragad Fort is a historic hill fort located in Gadag district of Karnataka. Built on elevated rocky terrain, the fort offers impressive scenic views of the surrounding landscape. The fort contains strong defensive walls, gateways, and historical structures that reflect Karnataka’s regional military history. During ancient times, the fort served as an important defense point for local rulers. Visitors enjoy the peaceful environment, historical atmosphere, and panoramic hilltop views while exploring the fort."

            }

            "Gulbarga Fort" -> {
                story =
                    "Gulbarga Fort, situated in Kalaburagi district, is a massive historical structure built during the Bahmani Sultanate period. The fort is known for its strong defensive walls, large domes, ancient mosques, underground structures, and Persian style architecture. One of the major attractions inside the fort is the famous Jama Masjid, which reflects beautiful Islamic design and engineering. The fort played an important role in protecting the kingdom and served as an administrative center during medieval times. Massive cannons, wide pathways, and huge gates inside the fort demonstrate its military strength. Today, Gulbarga Fort attracts visitors interested in history, architecture, and cultural heritage."

            }

            "Kittur Fort" -> {
                story =
                    "Kittur Fort is an important symbol of bravery and resistance in Karnataka’s history. The fort is associated with Rani Chennamma, one of India’s earliest freedom fighters who fought courageously against British rule. The fort contains historical buildings, temples, courtyards, and memorial structures that showcase the legacy of the queen and the kingdom of Kittur. Visitors learn about the struggles, sacrifices, and patriotism connected to Karnataka’s freedom movement. Kittur Fort continues to inspire people through its rich historical importance and stories of courage and leadership."

            }

            "Manjarabad Fort" -> {
                story =
                    "Manjarabad Fort is a unique star shaped fort built by Tipu Sultan near Sakleshpur in Karnataka. Surrounded by misty hills and greenery, the fort was designed for military defense and strategic observation of enemy movements. The fort’s architecture is highly impressive because of its symmetrical star design and strong stone construction. Visitors enjoy the breathtaking views of the Western Ghats along with the cool climate and peaceful environment. Hidden chambers, underground storage areas, and scenic viewpoints make the fort a popular tourist destination. Manjarabad Fort is a perfect combination of natural beauty, military engineering, and historical importance."

            }

            "Mirjan Fort" -> {
                story =
                    "Mirjan Fort is located near the coastal region of Karnataka and is surrounded by lush greenery and peaceful natural beauty. The fort is known for its tall watch towers, large gateways, and strong stone walls that reflect medieval architecture. Historically, the fort played an important role in trade and regional administration. Visitors are attracted by the calm atmosphere, scenic surroundings, and historical significance. The fort is also popular among photographers and tourists who enjoy exploring heritage sites surrounded by nature."

            }

            "Mudgal Fort" -> {
                story =
                    "Mudgal Fort is a medieval fort located in Raichur district and is famous for its strong defense structures and historical importance. The fort contains ancient walls, gateways, mosques, and inscriptions that reflect the architectural style of ancient South Indian kingdoms. During historical wars, the fort served as an important military base because of its strategic location. Visitors explore the fort to understand Karnataka’s military history, ancient engineering, and cultural heritage."

            }

            "Raichur Fort" -> {
                story =
                    "Raichur Fort is one of the most historically important forts in Karnataka and played a major role in battles between the Vijayanagara Empire and the Bahmani Sultanate. The fort contains massive stone walls, ancient gateways, inscriptions, and defensive structures that showcase medieval military engineering. Built strategically between the Krishna and Tungabhadra rivers, the fort was considered highly valuable during ancient times. Visitors explore the fort to understand Karnataka’s political history, warfare strategies, and architectural heritage. The fort continues to attract historians, tourists, and students from different regions."

            }

            "Savadatti Fort" -> {
                story =
                    "Savadatti Fort, also known as Saundatti Fort, is a historically important fort in Karnataka known for its regional cultural heritage and nearby temples. The fort area reflects ancient Karnataka traditions, architecture, and local history. Visitors often explore the historic surroundings along with religious places nearby. The peaceful environment and historical atmosphere make the fort an interesting destination for tourists, pilgrims, and history enthusiasts."

            }

            else -> {
                story =
                    "This fort is an important historical monument in Karnataka that reflects the rich cultural heritage, architecture, and traditions of ancient kingdoms. The fort attracts tourists, historians, and students who are interested in learning about Karnataka’s glorious past, historical battles, royal dynasties, and architectural beauty."

            }
        }

        storyText.text = story

        textToSpeech = TextToSpeech(this) {

            if (it == TextToSpeech.SUCCESS) {

                textToSpeech.language = Locale.US
            }
        }

        playStoryBtn.setOnClickListener {

            textToSpeech.speak(
                story,
                TextToSpeech.QUEUE_FLUSH,
                null,
                null
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()

        textToSpeech.stop()
        textToSpeech.shutdown()
    }
}