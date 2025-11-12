package com.sagar.practices_functions

fun fibnacciSeries(number: Int) :Int
{
    if(number==0)
    {
        return 0
    }
    else if(number==1)
    {
        return 1
    }
    else
    {
        return  fibnacciSeries(number-1) + fibnacciSeries(number-2)
    }
}

fun main()
{
    try
    {
        print("Enter Number size: ")
        val num1= readln().toInt();

        for(i:Int in 0..num1 step 1)
        {
            print(" ${fibnacciSeries(i)} ")
        }

    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}