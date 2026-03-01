package com.example.alexandrialeephotography

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class GalleryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        val title = findViewById<TextView>(R.id.title_gallery)
        val img1 = findViewById<ImageView>(R.id.img_couple1)
        val img2 = findViewById<ImageView>(R.id.img_couple2)
        val btnBack = findViewById<Button>(R.id.btn_backPortfolio)

        val category = intent.getStringExtra("CATEGORY")

        title.text = getString(R.string.gallery_title_format, category)

        when (category) {

            "Couples" -> {
                img1.setImageResource(R.drawable.img_couple1)
                img2.setImageResource(R.drawable.img_couple2)
            }

            "Kids" -> {
                img1.setImageResource(R.drawable.img_kids1)
                img2.setImageResource(R.drawable.img_kids2)
            }

            "Families" -> {
                img1.setImageResource(R.drawable.img_family1)
                img2.setImageResource(R.drawable.img_family2)
            }

            "Events" -> {
                img1.setImageResource(R.drawable.img_event1)
                img2.setImageResource(R.drawable.img_event2)
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}