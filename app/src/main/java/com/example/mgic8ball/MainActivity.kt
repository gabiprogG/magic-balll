package com.example.mgic8ball

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val play = findViewById<Button>(R.id.play)
        val view_principal = findViewById<TextView>(R.id.view_principal)
        val nome = findViewById<TextView>(R.id.nome)
        var tela_inicial = true


        val respostas = listOf(
            "Sim ",
            "Não ",
            "Talvez hein "
        )


        play.setOnClickListener {

            if (nome.text.toString().isEmpty()) {
                Toast.makeText(this,"Não posso dar boas respostas sem saber seu nome 😁",Toast.LENGTH_LONG).show()

            } else {
                if (tela_inicial) {
                    tela_inicial = false
                    nome.visibility = View.INVISIBLE
                }

                val resposta = respostas.random() + nome.text
                view_principal.text = resposta
            }


        }


    }
}