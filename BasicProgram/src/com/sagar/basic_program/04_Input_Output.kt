package com.sagar.basic_program

fun main()
{
    print("Enter Username : ")
    val name:String= readln();
    var age : Int=0
    try
    {
       print("Enter User Age :")
       age = readln().toInt();
    }
    catch (e : Exception)
    {
       println("Enter valid input")
    }
    println("----------------------------------")
    println("User Name Is $name")
    println("User Age Is $age")

}