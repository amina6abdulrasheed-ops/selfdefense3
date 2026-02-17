package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val usernameTv = findViewById<TextView>(R.id.tvUsername)
        val emailTv = findViewById<TextView>(R.id.tvEmail)
        val phoneTv = findViewById<TextView>(R.id.tvPhone)
        val logoutBtn = findViewById<Button>(R.id.btnLogout)

        val sharedPref =
            getSharedPreferences("UserData", MODE_PRIVATE)

        val currentUser = sharedPref.getString("currentUser", null)

        val usersString = sharedPref.getString("users", "[]")
        val usersArray = JSONArray(usersString)

        for (i in 0 until usersArray.length()) {
            val user = usersArray.getJSONObject(i)

            if (user.getString("username") == currentUser) {

                usernameTv.text = "Username: ${user.getString("username")}"
                emailTv.text = "Email: ${user.optString("email", "Not Available")}"
                phoneTv.text = "Phone: ${user.getString("phone")}"
                break
            }
        }

        logoutBtn.setOnClickListener {
            sharedPref.edit()
                .putBoolean("isLoggedIn", false)
                .remove("currentUser")
                .apply()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
