package com.sagar.maps

fun main()
{
    val capitalCities = mapOf(
        "France" to "Paris",
        "Japan" to "Tokyo",
        "USA" to "Washington D.C.",
        "sagar" to "Paris"
    )

    println(capitalCities["France"]) // Output: Paris
    println(capitalCities)
}