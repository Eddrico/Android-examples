package com.example.diceroler

import android.widget.Button
import android.widget.TextView
import org.junit.Test
import org.junit.Assert.*

class rollDiceTest {
    @Test
    fun generateNumber() {
        var max = 6
        var dice = Dice(max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
        assert(dice.roll() in 1..max)
    }
}