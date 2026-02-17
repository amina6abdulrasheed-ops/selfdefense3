package com.example.shesecure

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val cardSOS = findViewById<LinearLayout>(R.id.cardSOS)
        val cardChatbot = findViewById<LinearLayout>(R.id.cardChatbot)
        val cardRoute = findViewById<LinearLayout>(R.id.cardRoute)
        val cardDefense = findViewById<LinearLayout>(R.id.cardDefense)
        val profileIcon = findViewById<ImageView>(R.id.profileImage)

        profileIcon.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }


        // 🔴 SOS
        cardSOS.setOnClickListener {
            startActivity(Intent(this, SosActivity::class.java))
        }

        // 🤖 Chatbot
        cardChatbot.setOnClickListener {
            startActivity(Intent(this, ChatbotActivity::class.java))
        }

        // 🗺 Route
        cardRoute.setOnClickListener {
            startActivity(Intent(this, RouteActivity::class.java))
        }

        // 🥋 Defense
        cardDefense.setOnClickListener {
            startActivity(Intent(this, DefenseActivity::class.java))
        }

        // 👤 Profile
        profileIcon.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
