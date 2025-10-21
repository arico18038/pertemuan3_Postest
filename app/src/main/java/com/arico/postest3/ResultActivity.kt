package com.arico.postest3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.arico.postest3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_KELAMIN = "data_kelamin"
    }

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val nama = intent.getStringExtra(DATA_NAMA) ?: ""
        val username = intent.getStringExtra(DATA_USERNAME) ?: ""
        val umur = intent.getStringExtra(DATA_UMUR) ?: ""
        val email = intent.getStringExtra(DATA_EMAIL) ?: ""
        val kelamin = intent.getStringExtra(DATA_KELAMIN) ?: ""

        // Tampilkan data ke TextView (sesuaikan id di layout)
        binding.apply {
            tampilNama.text = "Full Name: $nama"
            tampilUsername.text = "Username: $username"
            tampilUmur.text = "Age: $umur"
            tampilEmail.text = "Email: $email"
            tampilKelamin.text = "Gender: $kelamin"
        }
    }
}
