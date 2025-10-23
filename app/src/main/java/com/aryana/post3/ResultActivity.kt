package com.aryana.post3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aryana.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val intent = intent
        val nama = intent.getStringExtra("EXTRA_NAMA")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val umur = intent.getStringExtra("EXTRA_UMUR")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        binding.apply {
            tampilNama.text = "Full Name: $nama"
            tampilUsername.text = "Username: $username"
            tampilUmur.text = "Age: $umur"
            tampilEmail.text = "Email: $email"
            tampilGender.text = "Gender: $gender"
        }
    }
}