package ejercicios

fun bloque2() {
    //Opcional
    val apodo: String? = null
    println("El apodo es: $apodo")

    //Operador elvis
    val resultadoApodo = apodo ?: "Sin apodo"
    println("Elvis dice: $resultadoApodo")

    //Llamada segura
    println("La longitud del apodo es de ${apodo?.length}")

    //Uso de let
    val correo: String? = "simonuwusierra@gmail.com"
    correo?.let {
        println("Correo enviado a $it")
    } ?: println("No hay correo para enviar")

    //Asercion no nula
    val valorNoNulo: String? = "holaa"
    println("Longitud del valor con !!: ${valorNoNulo!!.length}")
}