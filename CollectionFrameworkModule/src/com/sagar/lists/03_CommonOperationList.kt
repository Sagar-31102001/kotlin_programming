package com.sagar.lists

fun main()
{
    val number= listOf(1,2,3,4,5)
    println(number)
    println("Size Of List ${number.size}")
    println("Elements Contains Or Not ? ${number.contains(10)} ")

    println("First Element Is ${number.first()}")
    println("Last Element Is ${number.last()}")

    val numberDoubled=number.map { it*2 }
    println("Double Size : ${numberDoubled}")

    val evenNum=number.filter { it %2==0 }
    println(evenNum)
}