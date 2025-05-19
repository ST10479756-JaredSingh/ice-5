package com.example.pet

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    class pet(val name: String, val age: Int) {
        fun makeSound(): String {
            return "Woof!"
        }

        fun displayInfo(): String {
            return "Name: $name, age: $age"
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.textView)
        val info = findViewById<Button>(R.id.button)
        val sound = findViewById<Button>(R.id.button2)
        val pet = pet("Buddy", 3)

        sound.setOnClickListener {
            text.text = pet.makeSound()
        }

        info.setOnClickListener {
            text.text = pet.displayInfo()
        }
    }
}