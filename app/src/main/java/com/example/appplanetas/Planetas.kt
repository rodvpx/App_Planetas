package com.example.appplanetas

class Planetas {

    val mapPlanetas = mapOf(
        "Terra" to R.drawable.terra,
        "Marte" to R.drawable.marte,
        "Jupiter" to R.drawable.jupter,
        "Saturno" to R.drawable.saturno,
        "Urano" to R.drawable.urano,
        "Netuno" to R.drawable.netuno,
        "Vênus" to R.drawable.venus,
        "Mercúrio" to R.drawable.mercurio,
        "Plutão" to R.drawable.plutao
    )

    fun getPlanetas(): Set<String> {
        return mapPlanetas.keys
    }

    fun getImgPlantetas(nome: String): Int? {
        return mapPlanetas[nome]

    }
}