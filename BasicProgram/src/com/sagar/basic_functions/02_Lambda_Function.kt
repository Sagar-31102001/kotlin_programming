package com.sagar.basic_functions

fun main()
{
    // lambda
    var myLambda={
        println("hi i am lambda")
        println("sum of a and b is ${245 + 25}")
    }

    myLambda()

    println("-----------------------------------------")

    // find square of the given number
    var square={
        x:Int->x*x
    }
    val squareOfRes=square(5)
    println("Square Of Given Number Is $squareOfRes")

    // Addition Of Two Number
    println("---------------------------------------")
    var add={
        x:Int,y:Int-> x+y
    }
    println("Additon Of Two Number Is ${add(10,20)}")

}