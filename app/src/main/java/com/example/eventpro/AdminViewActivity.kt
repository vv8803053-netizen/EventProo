package com.example.eventpro

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class AdminViewActivity : AppCompatActivity() {

    private lateinit var rvProposals: RecyclerView
    private lateinit var proposalList: MutableList<Proposal>
    private lateinit var adapter: ProposalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_view)

        rvProposals = findViewById(R.id.rvProposals)
        rvProposals.layoutManager = LinearLayoutManager(this)
        proposalList = mutableListOf()

        val ref = FirebaseDatabase.getInstance("https://eventpro4-757a3-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("Proposals")

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                proposalList.clear()
                for (data in snapshot.children) {
                    val proposal = data.getValue(Proposal::class.java)
                    if (proposal != null) {
                        proposal.id = data.key
                        proposalList.add(proposal)
                    }
                }

                adapter = ProposalAdapter(proposalList) { selectedProp ->
                    val intent = Intent(this@AdminViewActivity, ProposalDetailActivity::class.java)

                    // PEMBETULAN: Pastikan semua key 'putExtra' sama dengan Detail Page
                    intent.putExtra("id", selectedProp.id)
                    intent.putExtra("title", selectedProp.title)
                    intent.putExtra("status", selectedProp.status)
                    intent.putExtra("organizer", selectedProp.organizer)
                    intent.putExtra("date", selectedProp.date)
                    intent.putExtra("venue", selectedProp.venue)
                    intent.putExtra("budget", selectedProp.budget)
                    intent.putExtra("description", selectedProp.description) // TUKAR DARI 'desc' KE 'description'

                    intent.putExtra("userType", "admin")
                    startActivity(intent)
                }
                rvProposals.adapter = adapter
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@AdminViewActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
