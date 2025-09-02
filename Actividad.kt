import kotlinx.coroutines.*;
fun main()= runBlocking {
    println("Iniciando cocina inteligente..")

    val scope = CoroutineScope(Dispatchers.Default)

    val arroz = scope.launch{
        delay(2000)
        println("Arroz Listo")
    }

    val papas = scope.launch{
        delay(1500)
        println("Papas listas")
    }

    val jugo = scope.launch{
        delay(1000)
        println("Jugo listo")
    }
    println("Preparando mesa..")
    joinAll(arroz, papas, jugo)
    println("Pedido listo!")

}