package com.example.shesecure

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class OtpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)

        val otpEt = findViewById<EditText>(R.id.etOtp)
        val verifyBtn = findViewById<MaterialButton>(R.id.btnVerify)

        val receivedOtp = intent.getStringExtra("otp")

        val sharedPref: SharedPreferences =
            getSharedPreferences("UserData", MODE_PRIVATE)

        verifyBtn.setOnClickListener {

            val enteredOtp = otpEt.text.toString().trim()

            if (enteredOtp == receivedOtp) {

                val password = sharedPref.getString("password", "Not found")

                Toast.makeText(
                    this,
                    "OTP Verified! Your Password: $password",
                    Toast.LENGTH_LONG
                ).show()

            } else {
                otpEt.error = "Invalid OTP"
                otpEt.requestFocus()
            }
        }
    }
}
