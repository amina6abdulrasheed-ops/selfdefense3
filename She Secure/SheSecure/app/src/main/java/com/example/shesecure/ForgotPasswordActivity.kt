package com.example.shesecure

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import kotlin.random.Random

class ForgotPasswordActivity : AppCompatActivity() {

    private var generatedOtp: Int = 0
    private var verifiedPhone: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val phoneEt = findViewById<EditText>(R.id.etPhone)
        val otpEt = findViewById<EditText>(R.id.etOtp)
        val newPasswordEt = findViewById<EditText>(R.id.etNewPassword)
        val sendOtpBtn = findViewById<Button>(R.id.btnSendOtp)
        val resetBtn = findViewById<Button>(R.id.btnResetPassword)

        val sharedPref =
            getSharedPreferences("UserData", MODE_PRIVATE)

        sendOtpBtn.setOnClickListener {

            val enteredPhone = phoneEt.text.toString().trim()

            if (enteredPhone.isEmpty()) {
                Toast.makeText(this, "Enter phone number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usersString = sharedPref.getString("users", "[]")
            val usersArray = JSONArray(usersString)

            var userExists = false

            for (i in 0 until usersArray.length()) {
                val user = usersArray.getJSONObject(i)
                if (user.getString("phone") == enteredPhone) {
                    userExists = true
                    break
                }
            }

            if (userExists) {

                generatedOtp = Random.nextInt(1000, 9999)
                verifiedPhone = enteredPhone

                Toast.makeText(
                    this,
                    "Demo OTP: $generatedOtp",
                    Toast.LENGTH_LONG
                ).show()

                otpEt.visibility = View.VISIBLE
                newPasswordEt.visibility = View.VISIBLE
                resetBtn.visibility = View.VISIBLE

            } else {
                Toast.makeText(this, "Phone number not registered", Toast.LENGTH_SHORT).show()
            }
        }

        resetBtn.setOnClickListener {

            val enteredOtp = otpEt.text.toString().trim()
            val newPassword = newPasswordEt.text.toString().trim()

            if (enteredOtp.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (enteredOtp.toInt() != generatedOtp) {
                Toast.makeText(this, "Invalid OTP", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usersString = sharedPref.getString("users", "[]")
            val usersArray = JSONArray(usersString)

            for (i in 0 until usersArray.length()) {
                val user = usersArray.getJSONObject(i)
                if (user.getString("phone") == verifiedPhone) {
                    user.put("password", newPassword)
                    break
                }
            }

            sharedPref.edit()
                .putString("users", usersArray.toString())
                .apply()

            Toast.makeText(this, "Password Reset Successful", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
