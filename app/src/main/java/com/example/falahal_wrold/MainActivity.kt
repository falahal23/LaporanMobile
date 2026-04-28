package com.example.falahal_wrold

import android.os.Bundle
import android.util.Log // Import Logcat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Penanganan System Bars (Edge-to-Edge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi View
        val inputAlas = findViewById<EditText>(R.id.inputAlas)
        val inputTinggi = findViewById<EditText>(R.id.inputTinggi)
        val btnHitungSegitiga = findViewById<Button>(R.id.btnHitungSegitiga)

        val inputPanjang = findViewById<EditText>(R.id.inputPanjang)
        val inputLebar = findViewById<EditText>(R.id.inputLebar)
        val inputTinggiBalok = findViewById<EditText>(R.id.inputTinggiBalok)
        val btnHitungBalok = findViewById<Button>(R.id.btnHitungBalok)

        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        // Logika Hitung Segitiga
        btnHitungSegitiga.setOnClickListener {
            val alas = inputAlas.text.toString().toDoubleOrNull() ?: 0.0
            val tinggi = inputTinggi.text.toString().toDoubleOrNull() ?: 0.0
            val hasil = 0.5 * alas * tinggi

            tvHasil.text = "Luas Segitiga: $hasil"
            Log.d("HASIL_HITUNG", "Menghitung Segitiga: Alas=$alas, Tinggi=$tinggi, Hasil=$hasil")
        }

        // Logika Hitung Balok
        btnHitungBalok.setOnClickListener {
            val p = inputPanjang.text.toString().toDoubleOrNull() ?: 0.0
            val l = inputLebar.text.toString().toDoubleOrNull() ?: 0.0
            val t = inputTinggiBalok.text.toString().toDoubleOrNull() ?: 0.0
            val hasil = p * l * t

            tvHasil.text = "Volume Balok: $hasil"
            Log.d("HASIL_HITUNG", "Menghitung Balok: P=$p, L=$l, T=$t, Hasil=$hasil")
        }
    }
}