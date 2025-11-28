package com.example.microwins

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        findViewById<Button>(R.id.btnProfToDash).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        findViewById<Button>(R.id.btnProfToAdd).setOnClickListener {
            startActivity(Intent(this, AddWinActivity::class.java))
        }
        findViewById<Button>(R.id.btnProfToProgress).setOnClickListener {
            startActivity(Intent(this, WeeklyProgressActivity::class.java))
        }
    }
}
