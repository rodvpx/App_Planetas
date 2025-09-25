package com.example.appplanetas

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val imagem: ImageView by lazy { findViewById(R.id.imageView3) }
    private val combo: Spinner by lazy { findViewById(R.id.spinner) }
    private val planetas = Planetas()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nomesPlanetas = planetas.getPlanetas().toList()
        combo.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, nomesPlanetas
        ).apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        if (nomesPlanetas.isNotEmpty()) {
            planetas.getImgPlantetas(nomesPlanetas[0])?.let {
                imagem.setImageResource(it)
            }
        }

        combo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, posicao: Int, id: Long
            ) {

                val nomeSelecionado = nomesPlanetas[posicao]

                planetas.getImgPlantetas(nomeSelecionado)?.let {
                    imagem.setImageResource(it)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }
}