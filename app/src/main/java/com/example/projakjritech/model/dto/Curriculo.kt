package com.example.projakjritech.model.dto

class Curriculo {
    var id : Int = 0
    var informacoes : String? = null
    var candidato : String? = null
    var experienciaProfissional : String? = null
    var dataCadastro : String? = null
    var status : Int = 0

    override fun toString(): String {
        return """
            
            Id: $id
            Informacoes: $informacoes
            Candidato: $candidato
            Experiencia profissional: $experienciaProfissional
            Data de cadastro: $dataCadastro
            Status: $status
            """.trimIndent()
    }
}