package com.sagar.lists

fun main()
{
    val alpha=listOf("A","B")
    val mutableList=alpha.toMutableList() // convert immutable list to mutable list
    mutableList.add("C")
    println(mutableList)
    println(alpha)
}