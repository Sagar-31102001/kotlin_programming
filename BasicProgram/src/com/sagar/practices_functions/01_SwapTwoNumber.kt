package com.sagar.practices_functions

fun swap(num1:Int,num2:Int)
{
    val temp = num1
    val num1New = num2
    val num2New = temp

    println("After Swap: num1 = $num1New, num2 = $num2New")
}

fun main()
{
    try
    {
        print("Enter First Number  : ")
        val num1= readln().toInt();

        print("Enter Second Number : ")
        val num2= readln().toInt()

        println("Before Swap: num1 = $num1, num2 = $num2")

        swap(num1,num2)

        println("After Swap: num1 = $num1, num2 = $num2")

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}