package com.example.shesecure

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val usernameEt = findViewById<EditText>(R.id.etUsername)
        val emailEt = findViewById<EditText>(R.id.etEmail)   // ⭐ Added email
        val passwordEt = findViewById<EditText>(R.id.etPassword)
        val phoneEt = findViewById<EditText>(R.id.etPhone)
        val registerBtn = findViewById<Button>(R.id.btnSignUp)

        val sharedPref =
            getSharedPreferences("UserData", MODE_PRIVATE)

        registerBtn.setOnClickListener {

            val user = usernameEt.text.toString().trim()
            val email = emailEt.text.toString().trim()   // ⭐ Get email
            val pass = passwordEt.text.toString().trim()
            val ph = phoneEt.text.toString().trim()

            if (user.isEmpty() || email.isEmpty() || pass.isEmpty() || ph.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usersString = sharedPref.getString("users", "[]")
            val usersArray = JSONArray(usersString)

            // Check duplicate username
            for (i in 0 until usersArray.length()) {
                val existingUser = usersArray.getJSONObject(i)
                if (existingUser.getString("username") == user) {
                    Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            val newUser = JSONObject()
            newUser.put("username", user)
            newUser.put("email", email)     // ⭐ Save email
            newUser.put("password", pass)
            newUser.put("phone", ph)

            usersArray.put(newUser)

            sharedPref.edit()
                .putString("users", usersArray.toString())
                .apply()

            Toast.makeText(this, "Sign Up Successful", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
