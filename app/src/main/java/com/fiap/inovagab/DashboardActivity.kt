package com.fiap.inovagab

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        findViewById<TextView>(R.id.tvTotalIdeias).text = "Total de Ideias: 24"
        findViewById<TextView>(R.id.tvIdeiasAprovadas).text = "Ideias Aprovadas: 8"
        findViewById<TextView>(R.id.tvProjetosAtivos).text = "Projetos Ativos: 5"
        findViewById<TextView>(R.id.tvROI).text = "ROI Médio: 28%"
        findViewById<TextView>(R.id.tvEconomia).text = "Economia Gerada: R$ 1.2M"
        findViewById<TextView>(R.id.tvProdutividade).text = "Ganho de Produtividade: 15%"
    }
}