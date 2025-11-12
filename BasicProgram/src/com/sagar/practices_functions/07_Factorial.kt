package com.sagar.practices_functions


fun factorial(number:Int) : Int
{
    if(number==0 || number==1)
    {
        return 1;
    }
    else
    {
        return number * factorial(number-1)
    }
}

fun main()
{
    try
    {
        print("Enter Number size: ")
        val num1= readln().toInt();
        val fact=factorial(num1)
        println("The Factorial Is : $fact")
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}