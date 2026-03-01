package com.example.alexandrialeephotography

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPortfolio = findViewById<Button>(R.id.btn_portfolio)
        val btnServices = findViewById<Button>(R.id.btn_services)
        val btnBook = findViewById<Button>(R.id.btn_book)

        btnPortfolio.setOnClickListener {
            val intent = Intent(this, PortfolioActivity::class.java)
            startActivity(intent)
        }

        btnServices.setOnClickListener {
            val intent = Intent(this, ServicesActivity::class.java)
            startActivity(intent)
        }

        btnBook.setOnClickListener {
            val intent = Intent(this, SessionRequestActivity::class.java)
            startActivity(intent)
        }
    }
}