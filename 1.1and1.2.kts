fun printHello() {
    println("Hello World")
}
printHello()

2.0*3.0
2.times(3)

val i: Int = 6

val b1 = i.toByte()
println(b1)

val b2: Byte = 1 // OK, literals are checked statically
println(b2)
val i4: Int = b2.toInt() // OK!
println(i4)
val i5: String = b2.toString()
println(i5)
val i6: Double = b2.toDouble()
println(i6)
val numberOfFish = 5
val numberOfPlants = 12
"I have $numberOfFish fish" + " and $numberOfPlants plants"

if (numberOfFish > numberOfPlants) {
    println("Good ratio!")
} else {
    println("Unhealthy ratio")
}
// var x: Int = null
var x: Int? = null

var food: Int? = 6
food = food?.dec()
food = food?.dec() ?: 0
val len = "abc"!!.length
val arr = arrayOf("shark", "salmon", "minnow")
for (item in arr) print(item + " ")
for ((i, item) in arr.withIndex()) {
    println("Item $i = $item")
}
for (i in 1..5) print(i)
for (i in 5 downTo 1) print(i)
for (i in 1..10 step 2) print(i)
var bubbles = 0
while (bubbles < 3) { bubbles++ }

do { bubbles-- } while (bubbles > 0)

repeat(2) { println("A fish is swimming") }