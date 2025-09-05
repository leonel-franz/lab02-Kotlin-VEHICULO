package transporte

fun main() {
    // Vehículos
    val auto = Vehiculo("Toyota", "Corolla", capacidad = 5)
    auto.pasajeros = 4
    auto.info()

    val camion = Camion("Volvo", "FH", cargaMaxima = 18000)
    camion.info()

    val moto = Moto("Honda", "CBR")
    moto.pasajeros = 2
    moto.info()

    println("-----------")

    // Conductores
    val chofer = Chofer("Carlos")
    chofer.conducir()
    chofer.revisar()

    val repartidor = Repartidor("Luis")
    repartidor.conducir()
    repartidor.revisar()
}
