package com.fiap.inovagab

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import okhttp3.*
import org.json.JSONArray
import java.io.IOException

class IdeiasActivity : AppCompatActivity() {

    val ideias = mutableListOf<String>()
    val client = OkHttpClient()
    val handler = Handler(Looper.getMainLooper())
    lateinit var listView: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ideias)

        val perfil = intent.getStringExtra("PERFIL") ?: "OPERADOR"
        val etIdeia = findViewById<TextInputEditText>(R.id.etIdeia)
        val btnSalvar = findViewById<MaterialButton>(R.id.btnSalvarIdeia)
        listView = findViewById(R.id.listIdeias)

        if (perfil != "OPERADOR") {
            etIdeia.isEnabled = false
            btnSalvar.isEnabled = false
        }

        btnSalvar.setOnClickListener {
            val ideia = etIdeia.text.toString().trim()
            if (ideia.isNotEmpty()) {
                ideias.add(0, "💡 $ideia")
                atualizarLista()
                etIdeia.text?.clear()
                Toast.makeText(this, "Ideia cadastrada!", Toast.LENGTH_SHORT).show()
            }
        }

        buscarIdeiasAPI()
    }

    private fun buscarIdeiasAPI() {
        val request = Request.Builder()
            .url("https://jsonplaceholder.typicode.com/posts?_limit=5")
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                handler.post {
                    Toast.makeText(
                        this@IdeiasActivity,
                        "Erro ao carregar ideias da API",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val jsonArray = JSONArray(body)

                handler.post {
                    for (i in 0 until jsonArray.length()) {
                        val item = jsonArray.getJSONObject(i)
                        val titulo = item.getString("title")
                        ideias.add("🌐 $titulo")
                    }
                    atualizarLista()
                    Toast.makeText(
                        this@IdeiasActivity,
                        "✅ ${jsonArray.length()} ideias carregadas da API!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        })
    }

    private fun atualizarLista() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, ideias)
        listView.adapter = adapter
    }
}