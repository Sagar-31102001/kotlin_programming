package com.sagar.exception

class InsufficientBalanace(name:String) : Exception(name)

fun withDrawAmount(amt : Double)
{
    var bal:Double =2000.0

    try{
        if(bal < amt) {
                throw InsufficientBalanace("Insufficient balance ")
        }
    }
    catch (e:InsufficientBalanace)
    {
        println(e.message)
    }
}

fun main()
{
    withDrawAmount(3000.0)
}