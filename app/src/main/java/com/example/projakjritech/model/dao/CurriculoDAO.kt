package com.example.projakjritech.model.dao

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import com.example.projakjritech.model.dto.Curriculo
import com.example.projakjritech.model.services.ConexaoBD

class CurriculoDAO(contexto : Context) {
    private var objConexaoBD : ConexaoBD = ConexaoBD(contexto)
    private var bdJriTech : SQLiteDatabase = this.objConexaoBD.writableDatabase

    fun cadastrarCurriculo(objCurriculo: Curriculo) {
        val camposEValores = ContentValues()

        camposEValores.put("informacoes", objCurriculo.informacoes)
        camposEValores.put("candidato", objCurriculo.candidato)
        camposEValores.put("experienciaProfissional", objCurriculo.experienciaProfissional)
        camposEValores.put("dataCadastro", objCurriculo.dataCadastro)
        camposEValores.put("status", objCurriculo.status)

        this.bdJriTech.insert("tb_curriculo", null, camposEValores)
    }

    fun listarCurriculo() : List<Curriculo>{
        val listaDeCurriculos : MutableList<Curriculo> = ArrayList()

        val campos = arrayOf("pkidCurriculo", "informacoes", "candidato", "experienciaProfissional", "dataCadastro", "status")

        val cursor = this.bdJriTech.query("tb_curriculo", campos, null, null,null,null,null)

        while (cursor.moveToNext()){
            val objCurriculo = Curriculo()

            objCurriculo.id = cursor.getInt(0)
            objCurriculo.informacoes = cursor.getString(1)
            objCurriculo.candidato = cursor.getString(2)
            objCurriculo.experienciaProfissional = cursor.getString(3)
            objCurriculo.dataCadastro = cursor.getString(4)
            objCurriculo.status = cursor.getInt(5)

            listaDeCurriculos.add(objCurriculo)
        }
        return listaDeCurriculos
    }

    fun alterarCurriculo(objCurriculo: Curriculo) {
        val camposEValores = ContentValues()

        camposEValores.put("informacoes", objCurriculo.informacoes)
        camposEValores.put("candidato", objCurriculo.candidato)
        camposEValores.put("experienciaProfissional", objCurriculo.experienciaProfissional)
        camposEValores.put("dataCadastro", objCurriculo.dataCadastro)
        camposEValores.put("status", objCurriculo.status)

        val id = arrayOf(objCurriculo.id.toString())

        this.bdJriTech.update("bdJriTech", camposEValores, "pkidcurriculo = ?", id)

    }

    fun excluirCurriculo(objCurriculo: Curriculo){
        val id = arrayOf(objCurriculo.id.toString())

        this.bdJriTech.delete("tb_curriculo", "pkidcurriculo = ?", id)
    }
}