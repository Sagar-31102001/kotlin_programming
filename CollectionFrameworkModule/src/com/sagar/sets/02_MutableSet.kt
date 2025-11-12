package com.sagar.sets

fun main()
{
    val numbers = mutableSetOf(1, 2, 3)
    numbers.add(4)
    numbers.remove(2)
    println(numbers) // Output: [1, 3, 4]
}