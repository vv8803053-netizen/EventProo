package com.example.eventpro

data class Proposal(
    var id: String? = null,
    var userId: String? = null,
    var title: String? = null,
    var status: String? = "New",
    var description: String? = null,
    var date: String? = null,
    var venue: String? = null,
    var budget: String? = null,
    var organizer: String? = null,
    var fileLink: String? = null // TAMBAH INI supaya sama dengan XML kau!
)

