package com.example.herogenerator

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fichasuperheroi.R

class MainActivity : AppCompatActivity() {

    private lateinit var edtCodinome: EditText
    private lateinit var btnCriarPerfil: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtCodinome = findViewById(R.id.dijiteCodnome)
        btnCriarPerfil = findViewById(R.id.btnPerfil)

        val sharedPref = getSharedPreferences("HeroPrefs", Context.MODE_PRIVATE)

        val codinomeSalvo = sharedPref.getString("codinome", null)
        if (codinomeSalvo != null) {
            edtCodinome.setText(codinomeSalvo)
        }

        btnCriarPerfil.setOnClickListener {
            val codinome = edtCodinome.text.toString().trim()

            if (codinome.isNotEmpty()) {
                with(sharedPref.edit()) {
                    putString("codinome", codinome)
                    apply()
                }

                val intent = Intent(this, CriacaoHeroiActivity::class.java)
                intent.putExtra("codinome", codinome)
                startActivity(intent)
            } else {
                edtCodinome.error = "Digite um codinome!"
            }
        }
    }
}