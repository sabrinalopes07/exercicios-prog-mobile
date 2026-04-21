package com.example.primeirotestesorteio

import android.os.Bundle
import android.view.View
import android.widget.TextView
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
    }

    // fun é a palavra chave para declarar uma função
    // view é o nome da variável que tem como tipo View (componente de interface)
    // acrescentar onclick no botão no xml
    fun sortear(view: View){

        // findViewById<TextView>() - procura um elemento na tela pelo ID
        // <TextView> - tipo do componente que estamos esperando (um texto)
        val textResultado = findViewById<TextView>(R.id.text_resultado)
        val numero = Random.nextInt(until = 11)
        textResultado.setText("Número sorteado: $numero")
    }
}