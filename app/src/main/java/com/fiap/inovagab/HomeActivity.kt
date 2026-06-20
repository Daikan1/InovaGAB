package com.fiap.inovagab

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val perfil = intent.getStringExtra("PERFIL") ?: "OPERADOR"

        val tvBemVindo = findViewById<TextView>(R.id.tvBemVindo)
        val tvPerfil = findViewById<TextView>(R.id.tvPerfil)
        val btnIdeias = findViewById<MaterialButton>(R.id.btnIdeias)
        val btnProjetos = findViewById<MaterialButton>(R.id.btnProjetos)
        val btnDashboard = findViewById<MaterialButton>(R.id.btnDashboard)
        val btnOrientacoes = findViewById<MaterialButton>(R.id.btnOrientacoes)

        tvBemVindo.text = "Bem-vindo!"
        tvPerfil.text = "Perfil: $perfil"

        when (perfil) {
            "OPERADOR" -> {
                btnProjetos.isEnabled = false
                btnDashboard.isEnabled = false
            }
            "GESTOR" -> {
                btnDashboard.isEnabled = false
            }
            "LIDER" -> {
                // acesso total
            }
        }

        btnIdeias.setOnClickListener {
            val intent = Intent(this, IdeiasActivity::class.java)
            intent.putExtra("PERFIL", perfil)
            startActivity(intent)
        }

        btnProjetos.setOnClickListener {
            val intent = Intent(this, ProjetosActivity::class.java)
            intent.putExtra("PERFIL", perfil)
            startActivity(intent)
        }

        btnDashboard.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }

        btnOrientacoes.setOnClickListener {
            val intent = Intent(this, OrientacoesActivity::class.java)
            intent.putExtra("PERFIL", perfil)
            startActivity(intent)
        }
    }
}