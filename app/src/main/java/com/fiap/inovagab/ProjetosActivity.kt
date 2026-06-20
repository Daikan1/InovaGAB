package com.fiap.inovagab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ProjetosActivity : AppCompatActivity() {

    val projetos = mutableListOf(
        "Projeto: Frota Inteligente - Em andamento",
        "Projeto: App Motorista - Concluído",
        "Projeto: BI Logística - Planejamento"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_projetos)

        val perfil = intent.getStringExtra("PERFIL") ?: "GESTOR"
        val etProjeto = findViewById<TextInputEditText>(R.id.etProjeto)
        val btnSalvar = findViewById<MaterialButton>(R.id.btnSalvarProjeto)
        val listView = findViewById<ListView>(R.id.listProjetos)

        atualizarLista(listView)

        if (perfil == "LIDER") {
            etProjeto.isEnabled = false
            btnSalvar.isEnabled = false
        }

        btnSalvar.setOnClickListener {
            val projeto = etProjeto.text.toString().trim()
            if (projeto.isNotEmpty()) {
                projetos.add("Projeto: $projeto - Planejamento")
                atualizarLista(listView)
                etProjeto.text?.clear()
                Toast.makeText(this, "Projeto cadastrado!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun atualizarLista(listView: ListView) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, projetos)
        listView.adapter = adapter
    }
}