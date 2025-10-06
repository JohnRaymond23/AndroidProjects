package com.example.androidmaster.sintaxis

fun main() {
    result(true)
   
    // Definir un mes (por ejemplo, el mes 5 para Mayo)
    val mes = 5

    // Llamar a la función getMonth y almacenar el resultado
    val nombreDelMes = getMonth(mes)

    // Imprimir el resultado en la consola
    println("El mes $mes es: $nombreDelMes")
}

fun result(valor: Any){
    when(valor) {
        is Int -> valor + valor
        is String -> println(valor)
        is Boolean -> if(valor) println("El valor booleano es verdadero: $valor")
    }
}

fun getSemester(month: Int){
    when(month){
        in 1..6 -> println("Primer semestre")
        in 7.. 12 -> println("Segundo semestre")
        !in 1 .. 12 -> println("Semestre no valido")
        //else -> println("Semestre no valido")
    }
}

//El When es similar en función a un switch. Esta función recibe un entero y devuelve como dato de salida un String
fun getMonth(mes: Int): String {
    when(mes){
        1 -> return "Enero"
        2 -> return "Febrero"
        3 -> return "Marzo"
        4 -> return "Abril"
        5 -> return "Mayo"
        6 -> return "Junio"
        7 -> return "Julio"
        8 -> return "Agosto"
        9 -> return "Septiembre"
        10 -> return "Octubre"
        11 -> return "Noviembre"
        12 -> return "Diciembre"
        else -> return "No es un mes valido"
    }
}