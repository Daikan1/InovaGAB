package com.fiap.inovagab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class OrientacoesActivity : AppCompatActivity() {

    val orientacoes = mutableListOf(
        "Foco em eficiência operacional na logística",
        "Redução de custos com tecnologia",
        "Engajamento de colaboradores na inovação"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orientacoes)

        val perfil = intent.getStringExtra("PERFIL") ?: "OPERADOR"
        val etOrientacao = findViewById<TextInputEditText>(R.id.etOrientacao)
        val btnSalvar = findViewById<MaterialButton>(R.id.btnSalvarOrientacao)
        val listView = findViewById<ListView>(R.id.listOrientacoes)

        atualizarLista(listView)

        if (perfil != "LIDER") {
            etOrientacao.isEnabled = false
            btnSalvar.isEnabled = false
        }

        btnSalvar.setOnClickListener {
            val orientacao = etOrientacao.text.toString().trim()
            if (orientacao.isNotEmpty()) {
                orientacoes.add(orientacao)
                atualizarLista(listView)
                etOrientacao.text?.clear()
                Toast.makeText(this, "Orientação salva!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun atualizarLista(listView: ListView) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, orientacoes)
        listView.adapter = adapter
    }
}