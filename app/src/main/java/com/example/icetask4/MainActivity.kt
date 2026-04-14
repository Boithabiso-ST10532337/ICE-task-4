package com.example.icetask4

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

fun main() {

    // Parallel arrays
    val productNames = arrayOf("Meat", "Bread", "Milk")
    val productPrices = arrayOf(100.0, 15.0, 20.0)
    val productStock = arrayOf(22, 50, 30)

    // Display all products
    println("Product List:\n")

    for (i in productNames.indices) {
        println("${i + 1}. ${productNames[i]} - R${productPrices[i]} - Stock: ${productStock[i]}")
    }
}