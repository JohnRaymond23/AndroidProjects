package com.example.androidmaster.sintaxis

fun main(){

    ifAnidado()

}

fun ifAnidado(){

    val animal = "Dog"

    if(animal == "Dog") {
        println("Es un perro")
    } else if(animal == "Bird") {
        println("Es un pajaro")
    } else if (animal == "Cat") {
        println("Es un gato")
    } else {
        println("No es uno de los animales esperados")
    }

}