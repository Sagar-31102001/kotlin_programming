package com.sagar.basic_functions

fun sayHellow()
{
    println("Hello how are you?")
}
fun ramu()
{
    println("Pani daal diya")
    println("Completed")
}

fun pintu(money:Int , things :String) : String
{
    println("OK")
    println("I am  going to buy $things for $money")
    println("done")
    return "Take $things  for $money"
}

fun main()
{
    sayHellow()

    ramu()

    val resultString=pintu(1000,"TV")
    println(resultString)
}