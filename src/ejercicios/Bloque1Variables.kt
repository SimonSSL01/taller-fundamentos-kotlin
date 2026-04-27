package ejercicios

object Constants {
    const val velocidadLuz = 299792458
}

fun bloque1() {
    //Perfil usuario
    val nombre = "Simón"
    var ciudad = "Pereira"
    println("Nombre: $nombre, Ciudad inicial: $ciudad")
    var ciudad = "Medellin"
    println("La ciudad nueva es: $ciudad \n")

    //Calculadora de años
    val anoNacimiento = 2007
    val anoActual = 2026
    val edad = anoActual - anoNacimiento
    println("El año de nacimiento es $anoNacimiento y tengo una edad aproximada de $edad")

    //Tipos explicitos
    val precioCoche: Double = 25000.50
    val pesoNaranja: Float = 0.25f
    val poblacionMundial: Long = 8289542622L
    println("El valor del coche es de $precioCoche, la naranja pesa $pesoNaranja kg y la poblacion mundial es de $poblacionMundial")

    //Inferencia
    val estaLloviendo = false
    println("¿Esta lloviendo? $estaLloviendo (Inferido: ${estaLloviendo::class.simpleName})")

    //Constantes reales
    println("La velocidad de la luez es de: ${Constants.velocidadLuz} m/s")
}