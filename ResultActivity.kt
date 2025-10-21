package com.mrayhan439.pmob3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.mrayhan439.pmob3.R

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvFullName = findViewById<TextView>(R.id.tvFullName)
        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val tvAge = findViewById<TextView>(R.id.tvAge)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvGender = findViewById<TextView>(R.id.tvGender)

        val name = intent.getStringExtra("nama")
        val username = intent.getStringExtra("namapengguna")
        val age = intent.getStringExtra("umur")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("jeniskelamin")

        tvFullName.text = name
        tvUsername.text = username
        tvAge.text = age
        tvEmail.text = email
        tvGender.text = gender
    }
}