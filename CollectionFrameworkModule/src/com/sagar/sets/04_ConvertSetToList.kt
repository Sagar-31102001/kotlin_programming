package com.sagar.sets

fun main()
{
    val list = listOf(1, 2, 2, 3)
    val set = list.toSet() // [1, 2, 3] — removes duplicates
    val newList = set.toList()

}