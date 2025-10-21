package com.arico.postest3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.arico.postest3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val nama = binding.inputFullName.text.toString().trim()
            val username = binding.inputUsername.text.toString().trim()
            val umur = binding.inputAge.text.toString().trim()
            val email = binding.inputEmail.text.toString().trim()
            val password = binding.inputPassword.text.toString().trim()
            val confirmPassword = binding.inputConfirmPassword.text.toString().trim()

            // Ambil gender dari radio group
            val gender = when (binding.radioGender.checkedRadioButtonId) {
                binding.rdbMale.id -> "Laki-laki"
                binding.rdbFemale.id -> "Perempuan"
                else -> ""
            }

            // Validasi input kosong
            if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() || email.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi password dan konfirmasi password
            if (password != confirmPassword) {
                Toast.makeText(this, "Password dan Confirm Password tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Jika lolos validasi, kirim data ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(ResultActivity.DATA_NAMA, nama)
                putExtra(ResultActivity.DATA_USERNAME, username)
                putExtra(ResultActivity.DATA_UMUR, umur)
                putExtra(ResultActivity.DATA_EMAIL, email)
                putExtra(ResultActivity.DATA_KELAMIN, gender)
            }
            startActivity(intent)
        }
    }
}
