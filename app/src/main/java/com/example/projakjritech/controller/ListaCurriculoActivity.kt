package com.example.projakjritech.controller

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projakjritech.R
import com.example.projakjritech.databinding.ActivityListaCurriculoBinding
import com.example.projakjritech.model.dao.CurriculoDAO
import com.example.projakjritech.model.dto.Curriculo

class ListaCurriculoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListaCurriculoBinding
    private lateinit var alterar: MenuItem
    private lateinit var excluir: MenuItem
    private lateinit var l : MutableList<Curriculo>
    private lateinit var objCurriculoDAO: CurriculoDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        this.binding = ActivityListaCurriculoBinding.inflate(layoutInflater)
        setContentView(this.binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.objCurriculoDAO = CurriculoDAO(this)

        this.l = objCurriculoDAO.listarCurriculo().toMutableList()

        val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, l)

        this.binding.lstLista.adapter = adaptador

        //lll

        registerForContextMenu(this.binding.lstLista)

        this.binding.btnCriarCurriculo.setOnClickListener {
            startActivity(Intent(this, CurriculoActivity::class.java))
        }
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        menuInflater.inflate(R.menu.menu_contexto, menu)

        this.alterar = menu!!.findItem(R.id.itm_alterar)
        this.excluir = menu.findItem(R.id.itm_excluir)

        this.alterar.setOnMenuItemClickListener {

            true
        }

        this.excluir.setOnMenuItemClickListener { menuItem ->
            val objCurriculoDaTela = menuItem.menuInfo as AdapterView.AdapterContextMenuInfo
            val objCurriculoAExcluir : Curriculo = this.l[objCurriculoDaTela.position]

            AlertDialog.Builder(this)
                .setIcon(R.drawable.ic_pesquisa)
                .setTitle("Excluir currículo?")
                .setMessage("Essa ação não pode ser desfeita. $objCurriculoAExcluir")
                .setNegativeButton("Não", null)
                .setPositiveButton("Sim", {_,_ ->
                    objCurriculoDAO.excluirCurriculo(objCurriculoAExcluir)
                    this.l.remove(objCurriculoAExcluir)
                    this.binding.lstLista.invalidateViews()
                    Toast.makeText(this, "Excluído com sucesso!", Toast.LENGTH_SHORT).show()
                } )
                .create()
                .show()

            true
        }
    }
}