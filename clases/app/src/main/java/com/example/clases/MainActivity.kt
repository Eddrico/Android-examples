package com.example.clases

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import kotlin.math.PI
import kotlin.math.sqrt

private const val TAG = "MainActivity"

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val squareCabin = SquareCabin(6, 50.0)
        val roundHut = RoundHut(3, 10.0)
        val roundTower = RoundTower(4, 15.5)

        with(squareCabin) {
            Log.d(TAG, "DEBUG: reporting technical information useful for debugging")
            Log.d(TAG, "\nSquare Cabin\n============")
            Log.d(TAG, "Capacity: ${capacity}")
            Log.d(TAG, "Material: ${buildingMaterial}")
            Log.d(TAG, "Floor area: ${floorArea()}")
        }

        with(roundHut) {
            Log.d(TAG, "\nRound Hut\n=========")
            Log.d(TAG, "Material: ${buildingMaterial}")
            Log.d(TAG, "Capacity: ${capacity}")
            Log.d(TAG, "Floor area: ${floorArea()}")
            Log.d(TAG, "Has room? ${hasRoom()}")
            getRoom()
            Log.d(TAG, "Has room? ${hasRoom()}")
            getRoom()
            Log.d(TAG, "Carpet size: ${calculateMaxCarpetSize()}")
        }

        with(roundTower) {
            Log.d(TAG, "\nRound Tower\n==========")
            Log.d(TAG, "Material: ${buildingMaterial}")
            Log.d(TAG, "Capacity: ${capacity}")
            Log.d(TAG, "Floor area: ${floorArea()}")
            Log.d(TAG, "Carpet size: ${calculateMaxCarpetSize()}")
        }
    }
}

abstract class Dwelling(private var residents: Int) {
    abstract val buildingMaterial: String
    abstract val capacity: Int

    abstract fun floorArea(): Double
    fun hasRoom(): Boolean {
        return residents < capacity
    }
    fun getRoom() {
        if (capacity > residents) {
            residents++
            Log.d(TAG, "You got a room!")
        } else {
            Log.d(TAG, "Sorry, at capacity and no rooms left.")
        }
    }
}

class SquareCabin(residents: Int, val length: Double) : Dwelling(residents) {
    override val buildingMaterial = "Wood"
    override val capacity = 6

    override fun floorArea(): Double {
        return length * length
    }
}
open class RoundHut(
    val residents: Int, val radius: Double) : Dwelling(residents) {

    override val buildingMaterial = "Straw"
    override val capacity = 4

    override fun floorArea(): Double {
        return PI * radius * radius
    }
    fun calculateMaxCarpetSize(): Double {
        val diameter = 2 * radius
        return sqrt(diameter * diameter / 2)
    }
}

class RoundTower(
    residents: Int,
    radius: Double,
    val floors: Int = 2) : RoundHut(residents, radius) {

    override val buildingMaterial = "Stone"

    // Capacity depends on the number of floors.
    override val capacity = floors * 4

    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}
