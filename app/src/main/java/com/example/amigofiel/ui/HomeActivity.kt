package com.example.amigofiel.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.amigofiel.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Abrir tarjeta digital
        binding.btnCard.setOnClickListener {
            startActivity(Intent(this, CardActivity::class.java))
        }

        // Abrir escáner QR
        binding.btnScanner.setOnClickListener {
            startActivity(Intent(this, ScannerActivity::class.java))
        }
    }
}
