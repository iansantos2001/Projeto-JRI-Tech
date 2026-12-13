package com.example.projakjritech.controller

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projakjritech.R
import com.example.projakjritech.databinding.ActivityCurriculoBinding
import com.example.projakjritech.databinding.ActivityMainBinding
import com.example.projakjritech.model.dao.CurriculoDAO
import com.example.projakjritech.model.dto.Curriculo

class CurriculoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCurriculoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityCurriculoBinding.inflate(layoutInflater)
        setContentView(this.binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.binding.btnCadastrar.setOnClickListener {
            val objCurriculo = Curriculo()

            objCurriculo.informacoes = this.binding.edtInformacoes.text.toString()
            objCurriculo.candidato = this.binding.edtCandidato.text.toString()
            objCurriculo.experienciaProfissional = this.binding.edtExperienciaProfissional.text.toString()
            objCurriculo.dataCadastro = this.binding.edtData.text.toString()

            val objCurriculoDAO = CurriculoDAO(this)

            objCurriculoDAO.cadastrarCurriculo(objCurriculo)

            startActivity(Intent(this, ListaCurriculoActivity::class.java) )
        }

        this.binding.btnLimpar.setOnClickListener {
            this.binding.edtInformacoes.text.clear()
            this.binding.edtCandidato.text.clear()
            this.binding.edtExperienciaProfissional.text.clear()
            this.binding.edtData.text.clear()
        }
    }
}