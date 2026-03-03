package com.example.mycontact

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
        var  firstName: String  = "Jada";
        var lastName : String = "Prinsloo";
        var Address : String = " Bellhome stereet";
        var isMale: String = "False";
        var dayOfBirth : String = "30";
        var monthOfBirth : String = "August";
        var yearOfBirth : String = "2005";

        printin ("Hi" , firstName, lastName,"you live in", Address, )

    }

    private fun printin(
        string: String,
        firstName: String,
        lastName: String,
        string4: String,
        address: String
    ) {
    }
}