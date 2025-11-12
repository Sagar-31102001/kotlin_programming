package com.sagar.practices_session

fun findFactorial(number:Int)
{
    var fact:Int=1

    for(i:Int in 1..number step 1)
    {
        fact*=i
    }

    println("$number Giver Number Factorial Is $fact")
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        findFactorial(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}