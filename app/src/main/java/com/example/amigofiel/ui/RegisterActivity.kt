package com.example.amigofiel.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.amigofiel.R

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtTelefono = findViewById<EditText>(R.id.edtTelefono)
        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val txtLogin = findViewById<TextView>(R.id.txtLogin)

        btnRegistrar.setOnClickListener {
            val nombre = edtNombre.text.toString()
            val telefono = edtTelefono.text.toString()
            val correo = edtCorreo.text.toString()

            if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Registro exitoso\nUsuario: $nombre",
                    Toast.LENGTH_LONG
                ).show()

                // Aquí luego irá:
                // - Guardar en BD
                // - Generar folio
                // - Pasar a CardActivity
            }
        }

        txtLogin.setOnClickListener {
            finish() // regresa al login
        }
    }
}
