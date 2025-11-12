package com.sagar.basic_functions

// The function that takes another function as parameter or return another function is called Higher order functions.
// Callbacks are useful when you want to perform an action after something else finishes.
// Implementation Of Callback Function
fun sumOfTwoNum(
    num1:Int,
    num2:Int,
    callback: ()-> Unit // This is the call back means one function inside call another function
)
{
    println("Sum of two numbers is ${num1 + num2}")
    callback()
}

// Here Callback function not return
fun cube(num:Int ,
         callback: (message:String) -> Unit
         )
{
    println("Cube is ${num * num * num}")

    callback("cube calculated")
}

fun cube1(
    num:Int,
    callback: (message: String) -> Unit
) : (String) -> Unit
{
    println("Cube is ${num * num * num}")

    callback("cube calculated")

    return  callback
}

fun main()
{
    // way-1
    sumOfTwoNum(10,20,{
        println("I Am Call back Function way-1")
    })

    println("----------------------------------")
    // way-2 pass callback function

    sumOfTwoNum(20,40){
        println("I Am Call back Function way-2")
    }

    println("-----------------------------------")

    cube(10,{println(it)})

    println("-----------------------------------")

    var funReturn= cube1(3) {
        println(it)
    }

    funReturn("returned function")
}