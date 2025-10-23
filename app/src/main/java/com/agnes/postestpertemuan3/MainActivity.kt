package com.agnes.postestpertemuan3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.agnes.postestpertemuan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.edtNama.text.toString()
            val username = binding.edtUsername.text.toString()
            val age = binding.edtAge.text.toString()
            val email = binding.edtEmail.text.toString()
            val password = binding.edtPassword.text.toString()
            val confirmPassword = binding.edtConfirmPassword.text.toString()
            val gender = when {
                binding.rbLaki.isChecked -> "Laki-laki"
                binding.rbPerempuan.isChecked -> "Perempuan"
                else -> "Tidak dipilih"
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()
            ) {
                Toast.makeText(this, "Harap isi semua data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(ResultActivity.DATA_FULLNAME, fullName)
                putExtra(ResultActivity.DATA_USERNAME, username)
                putExtra(ResultActivity.DATA_AGE, age)
                putExtra(ResultActivity.DATA_EMAIL, email)
                putExtra(ResultActivity.DATA_GENDER, gender)
            }
            startActivity(intent)
        }
    }
}
