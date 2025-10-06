package com.example.androidmaster.sintaxis

fun main(){

    //Llamar función variablesNumericas desde el main
    variablesNumericas()
    showMyAge(29)
    showMyName("Juan")

    val myAdd = add(25, 25)
    println(myAdd)

    //Nulabilidad
    val exampleNull: String? = null
    println(exampleNull?.get(0) ?: "Es nulo")
}

fun add(firstNumber: Int, secondNumber: Int): Int {
    return firstNumber +  secondNumber
}

fun showMyName(myName: String){
    println("Mi nombre es $myName")
}

fun showMyAge(currentAge:Int){
    println("Tengo $currentAge años")
}

fun variablesNumericas(){
    val age: Int = 30
    println(age)

    val num_Grande: Long = 30830284030
    println(num_Grande)

    val decimal: Float = 30.54f
    println(decimal)

    val decimal_2: Double = 1334.54589458985949
    println(decimal_2)
}

fun variablesBoolean(){
    val booleanExample: Boolean = true
}

fun variablesAlfaNumericas(){
    val name = "Juan" //val - constante
    println(name) //Juan - String

    var stringExample: String = "Mi nombre es $name"
    println(stringExample)

    var charExample1: Char = 'w' //var - variable
}