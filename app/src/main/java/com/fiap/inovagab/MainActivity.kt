package com.fiap.inovagab

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etSenha = findViewById<TextInputEditText>(R.id.etSenha)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val senha = etSenha.text.toString().trim()

            when {
                email == "operador@gab.com" && senha == "123456" -> {
                    abrirTela("OPERADOR")
                }
                email == "gestor@gab.com" && senha == "123456" -> {
                    abrirTela("GESTOR")
                }
                email == "lider@gab.com" && senha == "123456" -> {
                    abrirTela("LIDER")
                }
                else -> {
                    Toast.makeText(this, "Email ou senha inválidos!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun abrirTela(perfil: String) {
        val intent = Intent(this, HomeActivity::class.java)
        intent.putExtra("PERFIL", perfil)
        startActivity(intent)
        finish()
    }
}