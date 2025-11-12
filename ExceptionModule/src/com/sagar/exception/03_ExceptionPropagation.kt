package com.sagar.exception

fun m1()
{
    println("M1() Method Start")
    m2()
    println("M1() Method End")
}

fun m2()
{
    println("M2() Method Start")
    val res=10/0
    println("The Result Is ${res}")
    println("M2() Method End")
}

fun main()
{
    println("Main Method Start")
    m1()
    println("Main Method End")
}