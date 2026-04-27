package ejercicios

fun Int.esNegativo(): Boolean = this < 0

fun String.quitarEspacios(): String = this.replace(" ", "")

fun ejecutarBloque6() {
    // Lista de Compras
    val listaCompras = mutableListOf("Cereal", "Queso", "Huevos")
    println("Lista inicial: $listaCompras")
    listaCompras.add("Café")
    listaCompras.removeAt(1)
    println("Lista modificada: $listaCompras")

    //Filtro de Precios
    val precios = listOf(100000, 5000, 25000, 1000, 40000, 8000)
    val baratos = precios.filter { it < 10000 }
    println("Precios menores a 10000: $baratos")

    //Buscador
    val amigos = listOf("Juan", "Jose", "Samuel", "Ana")
    val primerConA = amigos.find { it.startsWith("A") }
    println("Primer amigo con 'A': $primerConA")

    //Extensión de Int
    val numero = -5
    println("¿Es $numero negativo? ${numero.esNegativo()}")

    //Extensión de String
    val textoConEspacios = "h o l a   c o m o   e s t a n"
    println("Texto original con espacios: '$textoConEspacios'")
    println("Texto sin espacios: '${textoConEspacios.quitarEspacios()}'")
}