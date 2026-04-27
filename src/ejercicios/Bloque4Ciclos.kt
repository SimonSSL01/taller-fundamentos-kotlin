package ejercicios

fun bloque4() {
     //Conteo Simple
    for (i in 1..10) {
        println("$i ")
    }

    //Cuenta Regresiva
    for (i in 10 downTo 1) {
        println("$i ")
    }

    //Saltos de 3
    for (i in 1..20 step 3) {
        println("$i ")
    }

    //While Infinito
    var energia = 5
    println("Descargando: ")
    while (energia > 0) {
        print("[$energia%] ")
        energia--
    }
    println("Sin energía")

    //Do While
    var contrasena: String
    var intentos = 0
    do {
        contrasena = if (intentos < 2) "abcd" else "1234"
        println("   Intento ${intentos + 1}: Ingresando '$contrasena'")
        intentos++
    } while (contrasena != "1234")
    println("Acceso concedido!")
}