package com.example.alexandrialeephotography

import android.app.DatePickerDialog
import android.icu.util.Calendar
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast

class SessionRequestActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_session_request)

        val name = findViewById<EditText>(R.id.txt_name)
        val email = findViewById<EditText>(R.id.txt_email)
        val phone = findViewById<EditText>(R.id.editTextPhone)
        val dateField = findViewById<EditText>(R.id.editTextDate)

        val spinnerPackage = findViewById<Spinner>(R.id.spinner_packageSelect)
        val spinnerSession = findViewById<Spinner>(R.id.spinner_sessionType)

        val btnSubmit = findViewById<Button>(R.id.btn_submit)
        val btnHome = findViewById<Button>(R.id.btn_home4)

        // Receive package from Services
        val selectedPackage = intent.getStringExtra("PACKAGE")
        selectedPackage?.let {
            val position = resources.getStringArray(R.array.array_packages).indexOf(it)
            spinnerPackage.setSelection(position)
        }

        // Date Picker
        dateField.setOnClickListener {
            val calendar = Calendar.getInstance()

            val picker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    dateField.setText("${month + 1}/$day/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            picker.show()
        }

        // Submit
        btnSubmit.setOnClickListener {
            val sessionType = spinnerSession.selectedItem.toString()

            if (name.text.isEmpty() ||
                email.text.isEmpty() ||
                phone.text.isEmpty() ||
                dateField.text.isEmpty()
            ) {
                Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Session booked successfully!",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        btnHome.setOnClickListener { finish() }
    }
}