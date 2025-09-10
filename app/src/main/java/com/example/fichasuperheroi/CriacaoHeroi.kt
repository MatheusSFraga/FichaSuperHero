package com.example.herogenerator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.fichasuperheroi.R

class CriacaoHeroiActivity : AppCompatActivity() {

    private lateinit var txtBoasVindas: TextView
    private lateinit var radioAlinhamento: RadioGroup
    private lateinit var cbVoo: CheckBox
    private lateinit var cbSuperForca: CheckBox
    private lateinit var cbTelepatia: CheckBox
    private lateinit var cbRajadas: CheckBox
    private lateinit var cbSuperVelocidade: CheckBox
    private lateinit var imgAvatar: ImageView
    private lateinit var btnGerarFicha: Button

    private val avatares = listOf(R.drawable.avatar1, R.drawable.avatar2, R.drawable.avatar3)
    private var avatarIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criacao_heroi)

        // Inicializa componentes
        txtBoasVindas = findViewById(R.id.txtBoasVindas)
        radioAlinhamento = findViewById(R.id.radioAlinhamento)
        cbVoo = findViewById(R.id.cbVoo)
        cbSuperForca = findViewById(R.id.cbSuperForca)
        cbTelepatia = findViewById(R.id.cbTelepatia)
        cbRajadas = findViewById(R.id.cbRajadas)
        cbSuperVelocidade = findViewById(R.id.cbSuperVelocidade)
        imgAvatar = findViewById(R.id.imgAvatar)
        btnGerarFicha = findViewById(R.id.btnGerarFicha)

        val codinome = intent.getStringExtra("codinome") ?: "Herói"
        txtBoasVindas.text = "Personalize o perfil de: $codinome"

        imgAvatar.setOnClickListener {
            avatarIndex = (avatarIndex + 1) % avatares.size
            imgAvatar.setImageResource(avatares[avatarIndex])
        }

        btnGerarFicha.setOnClickListener {
            val alinhamento = when (radioAlinhamento.checkedRadioButtonId) {
                R.id.rbHeroi -> "Herói"
                R.id.rbVilao -> "Vilão"
                R.id.rbAntiHeroi -> "Anti-herói"
                else -> "Não definido"
            }

            val poderes = mutableListOf<String>()
            if (cbVoo.isChecked) poderes.add("Voo")
            if (cbSuperForca.isChecked) poderes.add("Super-força")
            if (cbTelepatia.isChecked) poderes.add("Telepatia")
            if (cbRajadas.isChecked) poderes.add("Rajadas de Energia")
            if (cbSuperVelocidade.isChecked) poderes.add("Super-velocidade")

            val avatarAtual = avatares[avatarIndex]

            // Envia para Tela 3
            val intent = Intent(this, FichaHeroiActivity::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", ArrayList(poderes))
            intent.putExtra("avatar", avatarAtual)
            startActivity(intent)
        }
    }
}