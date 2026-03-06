package com.example.eventpro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProposalAdapter(
    private val proposalList: List<Proposal>,
    private val onItemClick: (Proposal) -> Unit
) : RecyclerView.Adapter<ProposalAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvProposalTitle)
        val tvSubtitle: TextView = itemView.findViewById(R.id.tvProposalSubtitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_proposal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val proposal = proposalList[position]
        holder.tvTitle.text = proposal.title
        holder.tvSubtitle.text = "Status: ${proposal.status}"

        holder.itemView.setOnClickListener { onItemClick(proposal) }
    }

    override fun getItemCount(): Int = proposalList.size
}

