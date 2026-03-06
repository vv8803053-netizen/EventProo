package com.example.eventpro

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class UserDashboardActivity : AppCompatActivity() {

    private lateinit var dbRef: DatabaseReference
    private lateinit var rvUserProposals: RecyclerView
    private lateinit var proposalList: ArrayList<Proposal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_dashboard)

        // Pastikan background beige dah set kat XML!
        rvUserProposals = findViewById(R.id.rvUserProposals)
        rvUserProposals.layoutManager = LinearLayoutManager(this)
        proposalList = arrayListOf()

        val currentUser = FirebaseAuth.getInstance().currentUser

        // URL DB kau dah betul
        dbRef = FirebaseDatabase.getInstance("https://eventpro4-757a3-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("Proposals")

        // Tapis ikut user yang tengah login
        val query = dbRef.orderByChild("userId").equalTo(currentUser?.uid)

        query.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                proposalList.clear()
                if (snapshot.exists()) {
                    for (propSnap in snapshot.children) {
                        val data = propSnap.getValue(Proposal::class.java)
                        if (data != null) {
                            data.id = propSnap.key
                            proposalList.add(data)
                        }
                    }

                    // Dalam loop onDataChange UserDashboardActivity
                    rvUserProposals.adapter = ProposalAdapter(proposalList) { selectedProp ->
                        val intent = Intent(this@UserDashboardActivity, ProposalDetailActivity::class.java)

                        intent.putExtra("id", selectedProp.id)
                        intent.putExtra("title", selectedProp.title)
                        intent.putExtra("status", selectedProp.status)
                        intent.putExtra("organizer", selectedProp.organizer)
                        intent.putExtra("date", selectedProp.date)
                        intent.putExtra("venue", selectedProp.venue)
                        intent.putExtra("budget", selectedProp.budget)
                        // TUKAR DISINI: Guna 'description' bukan 'desc' supaya sama dengan model class
                        intent.putExtra("description", selectedProp.description)

                        val type = if (currentUser?.email == "admin@gmail.com") "admin" else "user"
                        intent.putExtra("userType", type)

                        startActivity(intent)
                    }
                } else {
                    // Kalau takda data, bagitahu user
                    Toast.makeText(this@UserDashboardActivity, "You have no proposals yet.", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@UserDashboardActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
