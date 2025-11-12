package com.sagar.exception

fun handelException(firstNum:Int,secNum:Int)
{
    try
    {
        val result=firstNum/secNum;
        println("After Division Result Is ${result}")
    }
    catch (e: Exception)
    {
      println(e.message)
    }
    finally {
        println("It Is Finally Block")
    }
}
fun main()
{
    handelException(10,2)
    println("-----------------")
    handelException(10,0)
}