package com.sagar.practices_functions

fun printPattern3(row:Int)
{
    for(i:Int in 1..row step 1)
    {
       for(k:Int in  1.. row-i step 1)
       {
           print(" ")
       }

        for(j:Int in 1..i step 1)
        {
            print("*")
        }
        println()
    }
}
fun main()
{
    try
    {
        print("Enter row size: ")
        val num1= readln().toInt()
        printPattern3(num1)

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}