package com.example.herogenerator

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fichasuperheroi.R

class FichaHeroiActivity : AppCompatActivity() {

    private lateinit var imgAvatarFicha: ImageView
    private lateinit var txtCodinome: TextView
    private lateinit var txtAlinhamento: TextView
    private lateinit var txtPoderes: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ficha_heroi)

        // Inicializa componentes
        imgAvatarFicha = findViewById(R.id.imgAvatarFicha)
        txtCodinome = findViewById(R.id.txtCodinome)
        txtAlinhamento = findViewById(R.id.txtAlinhamento)
        txtPoderes = findViewById(R.id.txtPoderes)

        // Recebe dados da CriacaoHeroiActivity
        val codinome = intent.getStringExtra("codinome") ?: "Herói"
        val alinhamento = intent.getStringExtra("alinhamento") ?: "Não definido"
        val poderes = intent.getStringArrayListExtra("poderes") ?: arrayListOf()
        val avatarResId = intent.getIntExtra("avatar", R.drawable.avatar1)

        // Atualiza a UI
        imgAvatarFicha.setImageResource(avatarResId)
        txtCodinome.text = "Codinome: $codinome"
        txtAlinhamento.text = "Alinhamento: $alinhamento"
        txtPoderes.text = if (poderes.isNotEmpty()) "Poderes: ${poderes.joinToString(", ")}" else "Poderes: Nenhum"
    }
}