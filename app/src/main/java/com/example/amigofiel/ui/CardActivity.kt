package com.example.amigofiel.ui

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.amigofiel.databinding.ActivityCardBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter

class CardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ⚠️ DATOS DE EJEMPLO (luego vendrán de BD)
        val nombre = "Juan Pérez"
        val correo = "juan@email.com"
        val telefono = "2221234567"
        val folio = "170000002"

        val dataQR = """
            Nombre: $nombre
            Correo: $correo
            Teléfono: $telefono
            Folio: $folio
        """.trimIndent()

        // Mostrar datos
        binding.txtNombre.text = nombre
        binding.txtCorreo.text = correo
        binding.txtFolio.text = folio

        // Generar QR
        val qrBitmap = generateCode(dataQR, BarcodeFormat.QR_CODE)
        binding.imgQR.setImageBitmap(qrBitmap)

        // Generar Código de Barras
        val barcodeBitmap = generateCode(folio, BarcodeFormat.CODE_128)
        binding.imgBarcode.setImageBitmap(barcodeBitmap)
    }

    private fun generateCode(text: String, format: BarcodeFormat): Bitmap {
        val width = if (format == BarcodeFormat.QR_CODE) 500 else 700
        val height = if (format == BarcodeFormat.QR_CODE) 500 else 250

        val bitMatrix = MultiFormatWriter().encode(
            text,
            format,
            width,
            height
        )

        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(
                    x,
                    y,
                    if (bitMatrix[x, y]) Color.BLACK else Color.WHITE
                )
            }
        }
        return bitmap
    }
}
