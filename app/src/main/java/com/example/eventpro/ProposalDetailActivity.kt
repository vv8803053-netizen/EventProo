package com.example.eventpro

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class ProposalDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_proposal_detail)

        // 1. AMBIL DATA DARI INTENT
        val userType = intent.getStringExtra("userType") ?: "user"
        val id = intent.getStringExtra("id") ?: ""
        val title = intent.getStringExtra("title") ?: "No Title"
        val status = intent.getStringExtra("status") ?: "New"
        val description = intent.getStringExtra("description") ?: "No Description"
        val date = intent.getStringExtra("date") ?: "Not Set"
        val venue = intent.getStringExtra("venue") ?: "Not Set"
        val budget = intent.getStringExtra("budget") ?: "0.00"
        val organizer = intent.getStringExtra("organizer") ?: "Unknown"

        // 2. HUBUNGKAN DENGAN ID XML
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvStatus = findViewById<TextView>(R.id.tvDetailStatus)
        val tvDesc = findViewById<TextView>(R.id.tvDetailDesc)
        val tvOrganizer = findViewById<TextView>(R.id.tvDetailOrganizer)
        val tvBudget = findViewById<TextView>(R.id.tvDetailBudget)
        val tvDateVenue = findViewById<TextView>(R.id.tvDetailDateVenue) // Satu ID untuk dua data

        val btnApprove = findViewById<Button>(R.id.btnApprove)
        val btnReject = findViewById<Button>(R.id.btnReject)
        val btnPrint = findViewById<Button>(R.id.btnPrintPDF)

        // 3. SET TEXT KE UI
        tvTitle.text = title
        tvStatus.text = "STATUS: ${status.uppercase()}"
        tvOrganizer.text = "by $organizer"
        tvBudget.text = "💰 Budget: RM $budget"
        tvDesc.text = description
        tvDateVenue.text = "📅 $date | 📍 $venue"

        // 4. LOGIK BUTANG ADMIN VS USER
        if (userType == "admin") {
            btnPrint.visibility = View.GONE
            if (status.equals("New", ignoreCase = true)) {
                btnApprove.visibility = View.VISIBLE
                btnReject.visibility = View.VISIBLE
            } else {
                btnApprove.visibility = View.GONE
                btnReject.visibility = View.GONE
            }
        } else {
            btnApprove.visibility = View.GONE
            btnReject.visibility = View.GONE
            btnPrint.visibility = View.VISIBLE
        }

        // 5. UPDATE FIREBASE
        val dbRef = FirebaseDatabase.getInstance("https://eventpro4-757a3-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("Proposals").child(id)

        btnApprove.setOnClickListener {
            if (id.isNotEmpty()) {
                dbRef.child("status").setValue("Approved").addOnSuccessListener {
                    Toast.makeText(this, "Proposal Approved!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }

        btnReject.setOnClickListener {
            if (id.isNotEmpty()) {
                dbRef.child("status").setValue("Rejected").addOnSuccessListener {
                    Toast.makeText(this, "Proposal Rejected!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }

        btnPrint.setOnClickListener {
            Toast.makeText(this, "Generating PDF Report...", Toast.LENGTH_SHORT).show()
        }
    }
}
