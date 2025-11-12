package com.sagar.maps

fun main()
{
    val map = mapOf("A" to 1, "B" to 2)

    println(map.keys)    // Output: [A, B]
    println(map.values)  // Output: [1, 2]
    println(map.entries) // Output: [A=1, B=2]

    for ((key, value) in map)
    {
        println("$key => $value")
    }
}