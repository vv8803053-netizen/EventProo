package com.example.eventpro

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.eventpro.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser
        val userEmail = currentUser?.email

        // 1. User buat proposal baru
        binding.btnGetStarted.setOnClickListener {
            startActivity(Intent(this, CategoryActivity::class.java))
        }

        // 2. SMART TRACKER: Tentukan hala tuju ikut emel
        binding.btnCheckStatus.setOnClickListener {
            if (userEmail == "admin@gmail.com") {
                // Admin nampak SEMUA data (AdminViewActivity)
                startActivity(Intent(this, AdminViewActivity::class.java))
            } else {
                // User nampak data SENDIRI sahaja (UserDashboardActivity)
                startActivity(Intent(this, UserDashboardActivity::class.java))
            }
        }

        // 3. ADMIN ACCESS: Pagar keselamatan
        binding.btnAdmin.setOnClickListener {
            if (userEmail == "admin@gmail.com") {
                startActivity(Intent(this, AdminViewActivity::class.java))
            } else {
                Toast.makeText(this, "Akses Terhad! Hanya Admin dibenarkan.", Toast.LENGTH_LONG).show()
            }
        }
    }
}
