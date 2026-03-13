package com.example.contactactivity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Declarations
         val firstName = "Akhile"
         val lastName = "Goba"
         val address = "Cape Town"
         val male = true
         val dayOfBirth = 27
         val monthOfBirth = "July"
         val yearOfBirth = 2007

        printIn("Hi my name is $firstName $lastName and I live in $address,it is $male that I am male. I was born on $dayOfBirth $monthOfBirth $yearOfBirth.")

        val fullName = firstName + "" +lastName
        printIn("Full Name:$fullName")

        // Students current age
         val currentAge = 18

        // Amount of years until student turns 100
         val yearsTo100 = 100-currentAge

        // Students current age in months
         val ageInMonths = currentAge*12

        // Students current age in days (skipped leap years)
         val ageInDays = currentAge*365

        // Remainder when the students age is divided by 5
         val remainder = currentAge%5

        // print all results
         printIn("Years until 100:$yearsTo100")
         printIn("Students age in months:$ageInMonths")
         printIn("Students age in days:$ageInDays")
         printIn("Remainder when divided by 5:$remainder")

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun printIn(string: String) {}
}