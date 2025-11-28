package com.example.microwins

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvUserName: TextView
    private lateinit var tvWeeklyWins: TextView
    private lateinit var tvStreak: TextView
    private lateinit var tvTotalWins: TextView
    private lateinit var btnAddWin: LinearLayout
    private lateinit var btnProgress: LinearLayout
    private lateinit var navAddWin: LinearLayout
    private lateinit var navHistory: LinearLayout
    private lateinit var navProfile: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initViews()
        setupClickListeners()
        loadUserData()
    }

    private fun initViews() {
        tvUserName = findViewById(R.id.tvUserName)
        tvWeeklyWins = findViewById(R.id.tvWeeklyWins)
        tvStreak = findViewById(R.id.tvStreak)
        tvTotalWins = findViewById(R.id.tvTotalWins)
        btnAddWin = findViewById(R.id.btnAddWin)
        btnProgress = findViewById(R.id.btnProgress)
        navAddWin = findViewById(R.id.navAddWin)
        navHistory = findViewById(R.id.navHistory)
        navProfile = findViewById(R.id.navProfile)
    }

    private fun setupClickListeners() {
        btnAddWin.setOnClickListener {
            startActivity(Intent(this, AddWinActivity::class.java))
        }

        btnProgress.setOnClickListener {
            startActivity(Intent(this, ProgressActivity::class.java))
        }

        navAddWin.setOnClickListener {
            startActivity(Intent(this, AddWinActivity::class.java))
        }

        navHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun loadUserData() {
        // Load user data (in real app, from SharedPreferences or database)
        tvUserName.text = "Sarah! 👋"
        tvWeeklyWins.text = "23"
        tvStreak.text = "7"
        tvTotalWins.text = "156"
    }
}