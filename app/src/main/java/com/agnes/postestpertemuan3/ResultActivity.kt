package com.agnes.postestpertemuan3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.agnes.postestpertemuan3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    companion object {
        const val DATA_FULLNAME = "data_fullname"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fullname = intent.getStringExtra(DATA_FULLNAME)
        val username = intent.getStringExtra(DATA_USERNAME)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val gender = intent.getStringExtra(DATA_GENDER)

        binding.tvFullName.text = "Full Name : $fullname"
        binding.tvUsername.text = "Username : $username"
        binding.tvAge.text = "Age : $age"
        binding.tvEmail.text = "Email : $email"
        binding.tvGender.text = "Gender : $gender"
    }
}
