package com.example.amigofiel.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.amigofiel.databinding.ActivityScannerBinding
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class ScannerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityScannerBinding

    private val barcodeLauncher = registerForActivityResult(ScanContract()) { result ->
        if (result.contents != null) {
            binding.txtResult.text = "Resultado:\n${result.contents}"
        } else {
            binding.txtResult.text = "Escaneo cancelado"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScannerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        startScanner()
    }

    private fun startScanner() {
        val options = ScanOptions()
        options.setPrompt("Escanea el QR o código de barras")
        options.setBeepEnabled(true)
        options.setOrientationLocked(false)
        options.setDesiredBarcodeFormats(
            ScanOptions.QR_CODE,
            ScanOptions.CODE_128
        )

        barcodeLauncher.launch(options)
    }
}
