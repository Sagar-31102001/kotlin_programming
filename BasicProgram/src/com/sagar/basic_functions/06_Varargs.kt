package com.sagar.basic_functions

fun sumOfN_Number(vararg num:Int)
{
    println(num::class.java.name)
    println(num::class.simpleName)
    var sum:Int=0
    for(i:Int in 0 until num.size step 1)
    {
        sum+=num[i]
    }

    println("Sum Of All Number Is : $sum")
}
fun main()
{
    sumOfN_Number(2,3,5,32,6,1)
}