package com.sagar.lists

fun main()
{
    val fruitsList=mutableListOf("apple","banana","cherry")
    println(fruitsList)

    // after modify
    fruitsList.add("SSSS")
    fruitsList.remove("cherry")
    println(fruitsList)
}