package com.sagar.practices_session

fun checkNumber(number:Int)
{
    if(number%2==0)
    {
        println("This number Is Even ")
    }
    else
    {
        println("This Number Is Not Even")
    }
}

fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        checkNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}