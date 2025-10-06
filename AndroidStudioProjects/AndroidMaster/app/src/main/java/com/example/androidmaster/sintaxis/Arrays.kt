package com.example.androidmaster.sintaxis

fun main(){

    val weekDays = arrayOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo")
    println(weekDays[6]) //Domingo

    println(weekDays.size) //tamaño del array - 7 valores

    //Recorrer array
    for (position in weekDays.indices) {
        println(weekDays[position])
    }

    for (values in weekDays) println(values)

}