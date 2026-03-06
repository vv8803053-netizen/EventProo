package com.example.eventpro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        // Kita cari butang ikut ID yang kita buat dalam XML nanti
        val btnClub = findViewById<Button>(R.id.btnClub)
        val btnAcademic = findViewById<Button>(R.id.btnAcademic)
        val btnSports = findViewById<Button>(R.id.btnSports)

        btnClub.setOnClickListener { openForm("Club Activity") }
        btnAcademic.setOnClickListener { openForm("Academic") }
        btnSports.setOnClickListener { openForm("Sports") }
    }

    private fun openForm(category: String) {
        // AddProposalActivity akan MERAH sebab belum wujud. Kita buat kejap lagi.
        val intent = Intent(this, AddProposalActivity::class.java)
        intent.putExtra("EXTRA_CATEGORY", category)
        startActivity(intent)
    }
}

