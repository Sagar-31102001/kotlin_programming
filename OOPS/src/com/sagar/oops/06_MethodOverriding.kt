package com.sagar.oops

open class Animal
{
    open fun run()
    {
        println("Animals can run")
    }
}
class Tiger : Animal()
{

    override fun run()
    {
        println("Tiger can run very fast")
    }
}
fun main()
{

}