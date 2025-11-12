package com.sagar.practices_functions

fun checkGreastNumber(num1:Int,num2:Int,num3:Int)
{
    if ((num1>num2) && (num1>num3))
    {
        println("num1 is Greast Number : $num1")
    }
    else if((num2>num1) && (num2>num3))
    {
        println("num2 is Greast Number : $num2")
    }
    else if((num1==num2) && (num1==num3))
    {
        println("All Numbers Are Equals")
    }
    else
    {
        println("num3 is Greast Number : $num3")
    }
}
fun main()
{
    try
    {
        print("Enter A First Number :")
        val num1= readln().toInt()

        print("Enter A Second Number :")
        val num2= readln().toInt()

        print("Enter A Third Number :")
        val num3= readln().toInt()

        checkGreastNumber(num1,num2,num3)
    }
    catch (e : Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}