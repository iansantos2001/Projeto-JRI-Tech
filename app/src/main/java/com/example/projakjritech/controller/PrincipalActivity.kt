package com.example.projakjritech.controller

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projakjritech.R
import com.example.projakjritech.databinding.ActivityPrincipalBinding

class PrincipalActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPrincipalBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityPrincipalBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.binding.btnBurguerKing.setOnClickListener {
            startActivity(Intent(this, ListaCurriculoActivity::class.java))
        }

        this.binding.btnIfood.setOnClickListener {
            startActivity(Intent(this, ListaCurriculoActivity::class.java))
        }

        this.binding.btnCiee.setOnClickListener {
            startActivity(Intent(this, ListaCurriculoActivity::class.java))
        }

        this.binding.btnLojasRenner.setOnClickListener {
            startActivity(Intent(this, ListaCurriculoActivity::class.java))
        }
    }
}