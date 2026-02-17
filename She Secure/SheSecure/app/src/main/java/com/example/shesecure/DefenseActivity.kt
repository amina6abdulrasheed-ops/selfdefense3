package com.example.shesecure

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class DefenseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_defense)

        // Correct Button IDs (Matching Your XML)
        val btnBlock = findViewById<MaterialButton>(R.id.btnBlock)
        val btnKnee = findViewById<MaterialButton>(R.id.btnKnee)
        val btnEscape = findViewById<MaterialButton>(R.id.btnEscape)
        val btnTransport = findViewById<MaterialButton>(R.id.btnTransport)
        val btnMore = findViewById<MaterialButton>(R.id.btnPepper)

        // 1️⃣ Block Attack
        btnBlock.setOnClickListener {
            openYoutube("KVpxP3ZZtAc")
        }

        // 2️⃣ Knee Strike
        btnKnee.setOnClickListener {
            openYoutube("ZuAL5iKPbRA")
        }

        // 3️⃣ Emergency Escape (NOW ex02QPyegsM)
        btnEscape.setOnClickListener {
            openYoutube("ex02QPyegsM")
        }

// 4️⃣ Public Transport Safety (NOW fpbsJBCQFZU)
        btnTransport.setOnClickListener {
            openYoutube("fpbsJBCQFZU")
        }


        // 5️⃣ More Videos (YouTube Search)
        btnMore.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.youtube.com/results?search_query=self+defense+video")
            )
            startActivity(intent)
        }
    }

    // Function to open YouTube safely
    private fun openYoutube(videoId: String) {

        val appIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("vnd.youtube:$videoId")
        )

        val webIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://www.youtube.com/watch?v=$videoId")
        )

        try {
            startActivity(appIntent)
        } catch (e: Exception) {
            startActivity(webIntent)
        }
    }
}
