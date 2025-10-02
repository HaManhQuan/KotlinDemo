fun greet(name: String) {
    println("Hello, $name")
}

fun swim(speed: String = "fast") = println("Swimming $speed")
swim()
swim("slow")
swim(speed="turtle")

fun isHot(temp: Int) = temp > 30

fun fishFood(day: String) = when(day) {
    "Monday" -> "flakes"
    "Friday" -> "mosquitoes"
    else -> "nothing"
}

val decorations = listOf("rock", "pagoda", "plastic plant")
println(decorations.filter { it[0] == 'p' })

val lazy = decorations.asSequence().filter { it.contains("p") }
println(lazy.toList())

val waterFilter: (Int) -> Int = { dirty -> dirty / 2 }
println(waterFilter(20))

fun updateDirty(dirty: Int, op: (Int) -> Int) = op(dirty)
println(updateDirty(30, { it / 2 }))

