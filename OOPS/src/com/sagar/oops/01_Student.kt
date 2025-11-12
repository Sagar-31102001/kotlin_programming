package com.sagar.oops

class Student // Class Creation
{
    var name:String=""
    var id:Int=0
    var about:String=""
        get()
        {
            println("Getter Called ")
            return field
        }
        set(value) {
            field=value
        }

    fun sayHello()
    {
        println("Hello $about")
    }
}
fun main()
{
    println("Main Method Start")
    val student1=Student() // object creation
    student1.id=101
    student1.name="Sagar"
    student1.about="Engineer"

    println("name ${student1.name}")
    println("id ${student1.id}")
    println("about ${student1.about}")

    student1.sayHello()
    println("Main Method End")
}