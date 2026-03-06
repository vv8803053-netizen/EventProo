package com.example.eventpro

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.eventpro.databinding.ActivityAddProposalBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AddProposalActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddProposalBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProposalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            saveProposal()
        }
    }

    private fun saveProposal() {
        val currentUser = FirebaseAuth.getInstance().currentUser
        val uId = currentUser?.uid

        if (uId == null) {
            Toast.makeText(this, "Ralat: Sila login semula", Toast.LENGTH_SHORT).show()
            return
        }

        val dbRef = FirebaseDatabase.getInstance("https://eventpro4-757a3-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("Proposals")

        val proposalId = dbRef.push().key

        // Ambil input - Pastikan ID etTitle, etDesc dll wujud kat XML kau!
        val title = binding.etTitle.text.toString()
        val desc = binding.etDescription.text.toString() // Kalau merah, check ID kat XML!
        val organizer = binding.etOrganizer.text.toString()
        val budget = binding.etBudget.text.toString()
        val date = binding.etDate.text.toString()
        val venue = binding.etVenue.text.toString()

        val proposalData = Proposal(
            id = proposalId,
            userId = uId, // WAJIB simpan ID ni supaya boleh track balik
            title = title,
            status = "New",
            description = desc,
            organizer = organizer,
            budget = budget,
            date = date,
            venue = venue
        )

        if (proposalId != null) {
            dbRef.child(proposalId).setValue(proposalData).addOnSuccessListener {
                Toast.makeText(this, "Success! Data dah hantar.", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

