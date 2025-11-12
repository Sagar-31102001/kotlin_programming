package com.sagar.practices_functions

fun printPattern(row:Int,col:Int)
{
    for(i:Int in 1.. row step 1)
    {
        for(j:Int in 1..col step 1)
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

        print("Enter column size : ")
        val num2= readln().toInt()

        printPattern(num1,num2)

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}