package example.myapp

import kotlin.math.PI

class Aquarium(
    var length: Int = 100,
    var width: Int = 20,
    var height: Int = 40
) {
    fun printSize() {
        println("Aquarium size: $width x $length x $height cm")
        println("Volume: ${volume} liters")
    }

    var volume: Int
        get() = width * height * length / 1000
        set(value) {
            height = (value * 1000) / (width * length)
        }
}

open class BaseAquarium(
    open var length: Int = 100,
    open var width: Int = 20,
    open var height: Int = 40
) {
    open val shape = "rectangle"

    open var volume: Int
        get() = width * height * length / 1000
        set(value) {
            height = (value * 1000) / (width * length)
        }

    fun printSize() {
        println("Shape: $shape, Volume: $volume liters")
    }
}

class TowerTank(
    override var height: Int,
    var diameter: Int
) : BaseAquarium(length = diameter, width = diameter, height = height) {

    override val shape = "cylinder"

    override var volume: Int
        get() = (width/2 * length/2 * height / 1000 * PI).toInt()
        set(value) {
            height = ((value * 1000 / PI) / (width/2 * length/2)).toInt()
        }
}

abstract class AquariumFish {
    abstract val color: String
}

interface FishAction {
    fun eat()
}

class Shark: AquariumFish(), FishAction {
    override val color = "grey"
    override fun eat() = println("The shark is hunting and eating fish")
}

class Plecostomus: AquariumFish(), FishAction {
    override val color = "gold"
    override fun eat() = println("The plecostomus is eating algae")
}

data class Decoration(val rocks: String, val wood: String, val diver: String)

object GoldColor {
    val color = "gold"
}

enum class Color(val rgb: Int) {
    RED(0xFF0000),
    GREEN(0x00FF00),
    BLUE(0x0000FF)
}

fun main() {
    println("=== Aquarium ===")
    val aquarium = Aquarium()
    aquarium.printSize()
    aquarium.volume = 70
    aquarium.printSize()

    println("\n=== Tower Tank ===")
    val tower = TowerTank(height = 40, diameter = 25)
    tower.printSize()

    println("\n=== Fish ===")
    val shark = Shark()
    val pleco = Plecostomus()
    println("Shark color: ${shark.color}")
    shark.eat()
    println("Pleco color: ${pleco.color}")
    pleco.eat()

    println("\n=== Data class ===")
    val decoration = Decoration("granite", "wood", "diver")
    println(decoration)
    val (rock, wood, diver) = decoration
    println("Rock: $rock, Wood: $wood, Diver: $diver")

    println("\n=== Singleton & Enum ===")
    println("GoldColor = ${GoldColor.color}")
    println("Enum RED = ${Color.RED}, RGB = ${Color.RED.rgb}")
}
