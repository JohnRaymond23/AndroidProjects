package com.example.androidmaster.exercises

fun main() {
    val child = 5 //edad
    val adult = 28 //edad
    val senior = 87 //edad

    val notValid = 140 //edad no valida

    val isMonday = true

    println("The movie ticket price for a person aged $child is \$${ticketPrice(child, isMonday)}.")
    println("The movie ticket price for a person aged $adult is \$${ticketPrice(adult, isMonday)}.")
    println("The movie ticket price for a person aged $senior is \$${ticketPrice(senior, isMonday)}.")

    println("The movie ticket price for a person aged $notValid is \$${ticketPrice(notValid, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {

    if(age <= 12){
        return 15
    }else if(age >= 13 && age <= 60){
        if(isMonday){
            return 25
        }
        return 30
    }else if(age >= 61 && age <= 100){
        return 20
    }else{
        return -1
    }

}
