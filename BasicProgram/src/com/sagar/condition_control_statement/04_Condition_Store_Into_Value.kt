package com.sagar.condition_control_statement

fun main()
{
    val a:Int =10
    val b:Int =20

   val conditionValue=if(a>b)
    {
        a
    }
    else
    {
        b
    }

    println("The Value Is : $conditionValue ")
}