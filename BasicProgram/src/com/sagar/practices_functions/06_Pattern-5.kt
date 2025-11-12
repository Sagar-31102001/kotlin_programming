package com.sagar.practices_functions

fun printPattern4(row:Int)
{
    for(i:Int in row downTo  1 step 1)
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
        val num1= readln().toInt();
        printPattern4(num1)

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}