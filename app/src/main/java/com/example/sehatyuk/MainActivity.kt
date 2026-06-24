package com.example.sehatyuk

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Deklarasi komponen view
    private lateinit var etNama: EditText
    private lateinit var etBerat: EditText
    private lateinit var etTinggi: EditText
    private lateinit var etUmur: EditText
    private lateinit var tvHasil: TextView
    private lateinit var btnHitungBmi: Button
    private lateinit var btnHitungBmr: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Binding view (findViewById)
        etNama = findViewById(R.id.etNama)
        etBerat = findViewById(R.id.etBerat)
        etTinggi = findViewById(R.id.etTinggi)
        etUmur = findViewById(R.id.etUmur)
        tvHasil = findViewById(R.id.tvHasil)
        btnHitungBmi = findViewById(R.id.btnHitungBmi)
        btnHitungBmr = findViewById(R.id.btnHitungBmr)

        // Listener tombol "Hitung BMI"
        btnHitungBmi.setOnClickListener {
            val nama = etNama.text.toString()
            val beratStr = etBerat.text.toString()
            val tinggiStr = etTinggi.text.toString()
            val umurStr = etUmur.text.toString()

            // Panggil function validasi sebelum kalkulasi
            if (!validateInput(nama, beratStr, tinggiStr, umurStr)) {
                Toast.makeText(this, "Mohon lengkapi semua kolom input!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val berat = beratStr.toDouble()
            val tinggi = tinggiStr.toDouble()

            // Panggil function kalkulasi BMI
            val hasilBmi = calculateBMI(berat, tinggi)
            tvHasil.text = "Halo $nama,\n$hasilBmi"
        }

        // Listener tombol "Hitung BMR"
        btnHitungBmr.setOnClickListener {
            val nama = etNama.text.toString()
            val beratStr = etBerat.text.toString()
            val tinggiStr = etTinggi.text.toString()
            val umurStr = etUmur.text.toString()

            // Panggil function validasi sebelum kalkulasi
            if (!validateInput(nama, beratStr, tinggiStr, umurStr)) {
                Toast.makeText(this, "Mohon lengkapi semua kolom input!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val berat = beratStr.toDouble()
            val tinggi = tinggiStr.toDouble()
            val umur = umurStr.toInt()

            // Panggil function kalkulasi BMR
            val hasilBmr = calculateBMR(berat, tinggi, umur)
            tvHasil.text = "Halo $nama,\nKebutuhan Kalori Basal (BMR) Anda: %.2f kkal/hari".format(hasilBmr)
        }
    }

    /**
     * A. Function Validasi Input
     * Mengembalikan true jika semua field terisi, false jika ada yang kosong.
     */
    private fun validateInput(
        nama: String,
        berat: String,
        tinggi: String,
        umur: String
    ): Boolean {
        return nama.isNotBlank() && berat.isNotBlank() && tinggi.isNotBlank() && umur.isNotBlank()
    }

    /**
     * B. Function Perhitungan BMI & Kategori
     * BMI = berat(kg) / (tinggi(m))^2
     * Mengembalikan teks gabungan nilai dan kategori.
     */
    private fun calculateBMI(weight: Double, height: Double): String {
        val heightInMeter = height / 100
        val bmiValue = weight / (heightInMeter * heightInMeter)

        val kategori = when {
            bmiValue < 18.5 -> "Kurus"
            bmiValue < 25.0 -> "Normal"
            else -> "Kelebihan Berat Badan"
        }

        return "BMI Anda: %.1f (%s)".format(bmiValue, kategori)
    }

    /**
     * C. Function Perhitungan BMR Sederhana (Mifflin-St Jeor, versi pria)
     * BMR = (10 x berat) + (6.25 x tinggi) - (5 x umur) + 5
     * Mengembalikan nilai Double murni.
     */
    private fun calculateBMR(weight: Double, height: Double, age: Int): Double {
        return (10 * weight) + (6.25 * height) - (5 * age) + 5
    }
}