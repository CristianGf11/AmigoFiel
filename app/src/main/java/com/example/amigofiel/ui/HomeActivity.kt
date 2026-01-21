package com.example.amigofiel.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.amigofiel.R

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnMiTarjeta = findViewById<Button>(R.id.btnMiTarjeta)
        val btnEscanear = findViewById<Button>(R.id.btnEscanear)

        btnMiTarjeta.setOnClickListener {
            startActivity(Intent(this, CardActivity::class.java))
        }

        btnEscanear.setOnClickListener {
            startActivity(Intent(this, ScannerActivity::class.java))
        }
    }
}
