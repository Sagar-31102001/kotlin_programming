package com.sagar.condition_control_statement

fun main()
{
    // Way -1 // increment
    for(i:Int in 1..10)
    {
        println(i)
    }
    println("-----------------------------------------")
    // way-2 // decrement
    for(i:Int in 10 downTo  1)
    {
        println("way-2")
    }

    println("-----------------------------------")
    // way-3 //steps

    for(i:Int in 10 downTo 1 step 2)
    {
        println(i)
    }

    println("----------------------------------------")
    val favActivities: Array<String> = arrayOf("cricket", "chess", "music", "programming")

    for(str: String in favActivities)
    {
        println(str)
    }
}