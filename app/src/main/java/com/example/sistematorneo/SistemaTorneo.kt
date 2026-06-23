package com.example.sistematorneo

val datosParticipante = mutableMapOf<String, Int>()

fun main() {
    var continuar = true

    while (continuar) {

        mostrarMenu()
        val opcion = readLine()?.toIntOrNull() ?: 0

        when (opcion) {
            1 -> registrarParticipante()
            2 -> puntosParticipante()
            // 3 -> consultarVendedor()
            //4 -> mostrarEstadisticas()
            5 -> {
                println("¿Está seguro de salir? (S/N)")
                if (readLine()?.uppercase() == "S") return
            }
            else -> println("Opción no válida")
        }
    }
}

fun mostrarMenu() {
    println("""
            Sistema de registro de participantes de torneo
            1. Registrar participante
            2. Registrar puntos del participante
            3. Mostrar la información del participante (No se pudo)
            4. Mostrar estadística (No se pudo)
            5. Finalizar proceso
            Seleccione una opción:
        """.trimIndent())
}

fun registrarParticipante() {
    print("Ingresa el nombre del participante: ")
    val nombreParticipante = readLine() ?: ""

    if (nombreParticipante.isEmpty()) {
        println("Ingresa un nombre válido")
        return
    }
    if (datosParticipante[nombreParticipante] != null) {
        println("El vendedor ya está registrado.")
    } else {
        // En caso de que el usuario de qu no esté registrado, se inicia con '0' puntos
        datosParticipante[nombreParticipante] = 0
        println("Participante registrado")
    }
}

fun puntosParticipante() {
    println("Ingresa el nombre del participante a registrar puntos: ")
    val nombreParticipante = readln()

    if(datosParticipante[nombreParticipante] == null) {
        println("El usuario no existe")
    } else {
        println("Ingresa los puntos del participante: ")
        // El operador 'elvis' devolvería '0' en caso de que un valor sea nulo
        val puntosParticipante = readln().toIntOrNull() ?: 0

        if(puntosParticipante > 0) {
            val puntosRegistrados = datosParticipante[nombreParticipante] ?: 0
            datosParticipante[nombreParticipante] = puntosRegistrados + puntosParticipante
            println("El total de puntos registrados es: ${datosParticipante[nombreParticipante]}")
        } else {
            println("Los puntos deben de ser mayores a '0'")
        }
    }
}