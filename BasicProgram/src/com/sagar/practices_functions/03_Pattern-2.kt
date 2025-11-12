package com.sagar.practices_functions

fun printPattern1(row:Int)
{
    for(i:Int in 1.. row step 1)
    {
        for(j:Int in 1..i step 1)
        {
            print("* ")
        }
        println()
    }
}
fun main()
{
    try
    {
        print("Enter row size: ")
        val num1= readln().toInt();
        printPattern1(num1)

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}