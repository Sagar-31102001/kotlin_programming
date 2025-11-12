package com.sagar.basic_functions

fun greet(name: String = "Guest") {
    println("Hello, $name!")
}
fun main()
{
    print("Enter your name: ")
    val input = readLine().toString()
    val name = if(input.isNullOrBlank())
    {
        "Guest"
    }
    else
    {
        input
    }
    greet(name)
}