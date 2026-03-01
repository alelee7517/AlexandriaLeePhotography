package com.example.alexandrialeephotography

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class PortfolioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_portfolio)

        val btnCouples = findViewById<Button>(R.id.btn_couples)
        val btnKids = findViewById<Button>(R.id.btn_kids)
        val btnFamilies = findViewById<Button>(R.id.btn_families)
        val btnEvents = findViewById<Button>(R.id.btn_events)
        val btnBackHome = findViewById<Button>(R.id.btn_backToHome)
        val btnBook = findViewById<Button>(R.id.btn_book2)

        btnCouples.setOnClickListener { openGallery("Couples") }
        btnKids.setOnClickListener { openGallery("Kids") }
        btnFamilies.setOnClickListener { openGallery("Families") }
        btnEvents.setOnClickListener { openGallery("Events") }

        btnBackHome.setOnClickListener { finish() }

        btnBook.setOnClickListener {
            startActivity(Intent(this, SessionRequestActivity::class.java))
        }
    }

    private fun openGallery(category: String) {
        val intent = Intent(this, GalleryActivity::class.java)
        intent.putExtra("CATEGORY", category)
        startActivity(intent)
    }
}
