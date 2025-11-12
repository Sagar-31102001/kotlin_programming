package com.sagar.maps

fun main()
{
    val list = listOf("a" to 1, "b" to 2)
    val map = list.toMap()           // Converts list of pairs to map
    val backToList = map.toList()    // Converts map back to list of pairs

    println(map)
    println(backToList)
}