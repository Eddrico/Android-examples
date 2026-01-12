package com.example.diceroler

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rollButton :Button = findViewById(R.id.button)
        rollButton.setOnClickListener { rollDice() }
        rollDice()

        val luckyResult = findViewById<TextView>(R.id.luckyResult)
        val luckyMessage = findViewById<TextView>(R.id.luckyMessage)
        val dice = Dice(10,luckyResult, luckyMessage)
        val luckyButton :Button = findViewById(R.id.luckyButton)
        luckyButton.setOnClickListener { dice.luckyRoll() }
    }


    private fun rollDice() {
        val dice = Dice(6)
        val diceRoll = dice.roll()
        val diceImage: ImageView = findViewById(R.id.imageView)
        val drawableResource = when (diceRoll) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> {R.drawable.dice_6 }
        }
        diceImage.contentDescription = diceRoll.toString()
        diceImage.setImageResource(drawableResource)
        Toast.makeText(this, "Dice Rolled! $diceRoll", Toast.LENGTH_SHORT).show()
    }
}

class Dice(private val numSides: Int,
           private val luckyResult: TextView? = null,
           private val luckyMessage: TextView? = null) {
   private var luckyNumber = roll()

    fun roll(): Int {
        return (1..numSides).random()
    }

    fun luckyRoll(): Int {
        if(luckyResult != null && luckyMessage != null) {
            val diceRoll = roll()
            luckyResult.text = diceRoll.toString()
            if (diceRoll == luckyNumber) {
                luckyMessage.text = "You won"
                luckyNumber = roll()
            } else if (diceRoll == luckyNumber + 1 || diceRoll == luckyNumber - 1) {
                luckyMessage.text = "So close $luckyNumber"
            } else {
                luckyMessage.text = "Try again $luckyNumber"
            }
        }
        return luckyNumber
    }
}