package ejercicios

fun bloque3() {
    //Mayoria de edad
    val edad = 19
    if (edad >= 18) {
        println("Puedes votar")
    } else {
        println("No puedes votar")
    }

    //If como expresion
    val nota = 4.5
    val resultado = if (nota >= 3.3) "Aprobado" else "Reprobado"
    println("Resultado de nota: $resultado")

    //Semaforo
    val colorSemaforo = "Verde"
    when (colorSemaforo) {
        "Rojo" -> println("Pare")
        "Amarrillo" -> println("Siga")
        "Verde" -> println("Siga")
        else -> println("Color invalido")
    }

    //Rangos when
    val temperatura = 18
    when {
        temperatura < 15 -> println("Frio")
        temperatura in 15..25 -> println("Templado")
        temperatura > 25 -> println("Calor")
    }

    //Verificacion de tipo
    val variableX: Any = "Soy un dato tipo string"
    when (variableX) {
        is String -> println("Es un string")
        is Int -> println("Es un int")
        is Boolean -> println("Es un booleano")
    }
}