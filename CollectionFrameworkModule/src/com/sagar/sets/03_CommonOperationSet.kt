package com.sagar.sets

fun main()
{
    val setA = setOf(1, 2, 3)
    val setB = setOf(3, 4, 5)

    val union = setA.union(setB)       // [1, 2, 3, 4, 5]
    val intersect = setA.intersect(setB) // [3]
    val subtract = setA.subtract(setB) // [1, 2]

    println("-----------------------------------------")
    println(union)
    println(intersect)
    println(subtract)
}