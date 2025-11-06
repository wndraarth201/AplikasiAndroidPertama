package com.example.aplikasiandroidpertama

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inisialisasi view dari XML
        val inputUsername = findViewById<EditText>(R.id.editTextUsername)
        val inputPassword = findViewById<EditText>(R.id.editTextPassword)
        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)

        // Pengecekan null safety untuk mencegah error jika view tidak ditemukan
        if (inputUsername == null || inputPassword == null || buttonSubmit == null) {
            Toast.makeText(this, "Error: View tidak ditemukan. Periksa ID di XML.", Toast.LENGTH_LONG).show()
            return  // Hentikan eksekusi jika ada view yang null
        }

        // Handler untuk tombol Submit
        buttonSubmit.setOnClickListener {
            // Ambil teks dan trim spasi ekstra
            val username = inputUsername.text.toString().trim()
            val password = inputPassword.text.toString().trim()

            // Validasi: cek apakah kosong
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Username/password tidak boleh kosong",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Proses login...",
                    Toast.LENGTH_LONG
                ).show()
                // Tambahkan logika login nyata di sini (misalnya, validasi atau API call)
            }
        }

        // Untuk menyesuaikan padding dengan sistem bar (status bar, navigation bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
