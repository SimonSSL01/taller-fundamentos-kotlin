package ejercicios

fun saludar(nombre: String): String {
    return "Hola, $nombre, espero estes bien :)"
}

fun sumar(a: Int, b: Int) = a + b

fun crearRectangulo(ancho: Int, alto: Int = 10) {
    println("Rectangulo de $ancho x $alto")
}

fun convertirDolaresALocal(dolares: Double): Double {
    val tasaCambio = 3553.54
    return dolares * tasaCambio
}

fun ejecutarBloque5() {
    println("${saludar("Simón")}")

    println("Suma de 67 + 13 = ${sumar(67, 13)}")

    println("Haciendo un rectangulo con valor por defecto:")
    crearRectangulo(5)

    println("Haciendo un rectangulo con los valores nombrados:")
    crearRectangulo(ancho = 20, alto = 7)

    val usd = 270
    println("$usd USD equivalen a ${convertirDolaresALocal(usd)} de moneda local")
}