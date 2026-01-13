package com.fga.adivinar_numeros

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class GuessNumberActivity : AppCompatActivity() {

    private var randomNumber: Int = 0
    private lateinit var guessEditText: EditText
    private lateinit var resultText: TextView
    private lateinit var checkButton: Button
    private lateinit var restartButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        guessEditText = findViewById(R.id.guessEditText)
        resultText = findViewById(R.id.resultText)
        checkButton = findViewById(R.id.checkButton)
        restartButton = findViewById(R.id.restartButton)

        startGame()

        checkButton.setOnClickListener {
            checkGuess()
        }
        restartButton.setOnClickListener {
            startGame()
        }
    }

    private fun startGame() {
        randomNumber = Random.nextInt(0, 100)
        resultText.text = "¡Juego reiniciado! Adivina el número."
        guessEditText.setText("")
    }

    private fun checkGuess() {
        val guessString = guessEditText.text.toString()

        if (guessString.isEmpty()) {
            resultText.text = "Por favor, introduce un número."
            return
        }

        val guess = guessString.toInt()

        when {
            guess < randomNumber -> resultText.text = "El número es mayor."
            guess > randomNumber -> resultText.text = "El número es menor."
            else -> resultText.text = "¡Correcto! Has adivinado el número."
        }
    }
}