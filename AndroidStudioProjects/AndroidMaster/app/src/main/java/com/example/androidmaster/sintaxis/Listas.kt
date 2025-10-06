package com.example.androidmaster.sintaxis

fun main() {
    funList()
    mutableList()
}

fun mutableList() {
    val weekDays: MutableList<String> = mutableListOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo")
    weekDays.add(0, "newDay")
    println(weekDays)

    println("")
    weekDays.forEach { println(it) }
}

fun funList(){
    val diasSemana: List<String> = listOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo")

    println(diasSemana.size)
    //println(diasSemana[0]) - Lunes
    println(diasSemana)

    //println(diasSemana.last())

    for (valores in diasSemana) println(valores)
}