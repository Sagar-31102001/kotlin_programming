package com.sagar.practices_functions

fun printPrimeNumber(number: Int)
{
    for(i:Int in 1..number step 1)
    {
        var cnt=0
        for(j:Int in 1..i step 1)
        {
            if(i%j==0)
            {
                cnt++
            }
        }

        if(cnt==2)
        {
            println("Prime Number Is : $i")
        }
    }
}

fun main()
{
    try
    {
        print("Enter Number size: ")
        val num1= readln().toInt();
        printPrimeNumber(num1)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}