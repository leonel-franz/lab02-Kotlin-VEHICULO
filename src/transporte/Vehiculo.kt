package transporte

open class Vehiculo(
    open var marca: String = "Genérico",
    open var modelo: String = "Base",
    open var capacidad: Int = 4
) {
    init {
        // Usar valores por defecto o parámetros iniciales
        println("Se ha registrado un vehículo.")
    }

    // Getter y Setter
    open var pasajeros: Int = 0
        set(valor) {
            field = if (valor <= capacidad) valor else capacidad
        }

    open fun info() {
        println("Vehículo: $marca $modelo, Capacidad: $capacidad, Pasajeros actuales: $pasajeros")
    }
}

// Subclase Camion
class Camion(
    override var marca: String,
    override var modelo: String,
    var cargaMaxima: Int
) : Vehiculo(marca, modelo, capacidad = 2) {
    override fun info() {
        println("Camión: $marca $modelo, Pasajeros: $capacidad, Carga Máxima: ${cargaMaxima}kg")
    }
}

// Subclase Moto
class Moto(
    override var marca: String,
    override var modelo: String
) : Vehiculo(marca, modelo, capacidad = 2) {
    override fun info() {
        println("Moto: $marca $modelo, Pasajeros permitidos: $capacidad")
    }
}
