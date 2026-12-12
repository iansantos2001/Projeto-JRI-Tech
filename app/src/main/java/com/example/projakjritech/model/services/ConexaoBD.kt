package com.example.projakjritech.model.services

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexaoBD(contexto: Context) : SQLiteOpenHelper(contexto, NOME, null, VERSAO) {
companion object{
    const val NOME : String = "bd_jritech"
    const val VERSAO : Int = 1
    }

    override fun onCreate(bd_jritech: SQLiteDatabase?) {
        bd_jritech!!.execSQL("create table tb_curriculo(" +
                "pkidcurriculo integer not null primary key autoincrement," +
                "informacoes varchar(250) not null," +
                "candidato varchar(250) not null," +
                "experienciaProfissional varchar(250) not null," +
                "dataCadastro varchar(25) not null," +
                "status integer not null)")
    }

    override fun onUpgrade(
        p0: SQLiteDatabase?,
        p1: Int,
        p2: Int) {
        TODO("Not yet implemented")
    }
}