package com.example.alexandrialeephotography

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Spinner

class ServicesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_services)

        val spinnerPackages = findViewById<Spinner>(R.id.spinner)
        val btnBook = findViewById<Button>(R.id.btn_book)
        val btnHome = findViewById<Button>(R.id.btn_home3)

        btnBook.setOnClickListener {
            val selectedPackage = spinnerPackages.selectedItem.toString()

            val intent = Intent(this, SessionRequestActivity::class.java)
            intent.putExtra("PACKAGE", selectedPackage)
            startActivity(intent)
        }

        btnHome.setOnClickListener { finish() }
    }
}