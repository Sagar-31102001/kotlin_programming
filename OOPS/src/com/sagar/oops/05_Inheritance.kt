package com.sagar.oops


open class Father
{
    var balance:Double=10000.0

    open var gold:Int =1

    constructor()
    {
        println("No-Args Constructor")
    }
    fun displayFatherBal()
    {
        println("The Father Balance $balance")
    }
}

class Daughetr : Father()
{
    var bal:Double =2000.0

    override var gold:Int=2

    fun displayDaughetrBal()
    {
        println("The Daughter Balance ${super.balance}")
        super.displayFatherBal()
    }
}


fun main()
{
    val daughter=Daughetr()
    daughter.displayDaughetrBal()
    println(daughter.gold)
}