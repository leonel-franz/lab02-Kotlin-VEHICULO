package transporte

// Clase abstracta
abstract class Conductor(val nombre: String) {
    abstract val licencia: String
    abstract fun conducir()
}

// Interfaz
interface Mantenimiento {
    fun revisar()
}

// Subclase Chofer
class Chofer(nombre: String) : Conductor(nombre), Mantenimiento {
    override val licencia: String = "A3"

    override fun conducir() {
        println("$nombre está conduciendo un camión con licencia $licencia")
    }

    override fun revisar() {
        println("$nombre revisa el camión antes de salir")
    }
}

// Subclase Repartidor
class Repartidor(nombre: String) : Conductor(nombre), Mantenimiento {
    override val licencia: String = "B2"

    override fun conducir() {
        println("$nombre conduce una moto con licencia $licencia")
    }

    override fun revisar() {
        println("$nombre revisa la moto antes de repartir")
    }
}
