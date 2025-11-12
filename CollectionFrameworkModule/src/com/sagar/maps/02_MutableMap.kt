package com.sagar.maps

fun main()
{
    val ages = mutableMapOf("Alice" to 25, "Bob" to 30)
    ages["Charlie"] = 35  // Add new entry
    ages["Alice"] = 26    // Update existing entry
    ages.remove("Bob")    // Remove entry

    println(ages) // Output: {Alice=26, Charlie=35}
}