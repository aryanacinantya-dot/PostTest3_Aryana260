package com.aryana.post3

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.aryana.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var gender = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = etNama.text.toString()
                val username = etUsername.text.toString()
                val umur = etUmur.text.toString()
                val email = etEmail.text.toString()
                val password = etPassword.text.toString()
                val confirm = etConfirm.text.toString()

                val selectedGender = radioGender.checkedRadioButtonId
                if (selectedGender != -1) {
                    gender = findViewById<RadioButton>(selectedGender).text.toString()
                }

                if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() ||
                    email.isEmpty() || gender.isEmpty() || password.isEmpty() || confirm.isEmpty()
                ) {
                    Toast.makeText(this@MainActivity, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                } else if (password != confirm) {
                    Toast.makeText(this@MainActivity, "Password dan Confirm Password harus sama!", Toast.LENGTH_SHORT).show()
                } else {
                    val intent = Intent(this@MainActivity, ResultActivity::class.java).apply {
                        putExtra("EXTRA_NAMA", nama)
                        putExtra("EXTRA_USERNAME", username)
                        putExtra("EXTRA_UMUR", umur)
                        putExtra("EXTRA_EMAIL", email)
                        putExtra("EXTRA_GENDER", gender)
                    }
                    startActivity(intent)
                }
            }
        }
    }
}