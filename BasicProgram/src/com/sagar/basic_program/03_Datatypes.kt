package com.sagar.basic_program

fun main()
{
    // Character Data Type
    var ch:Char ='A'
    println("Student Grade Is : $ch")

    // Boolean Data Type
    var bool:Boolean =true
    println("4 is even ? ${bool}")

    // How to Create A Array
    val array=arrayOf(1,2,3,4,5,6,7)

    // index wise access the data
    println("0th index data ${array[0]}")

    // modify the data based on index

    array[0]=20
    println("After modification 0th index data ${array[0]}")

    // retrieve the data based on using loop

    for(i:Int in array)
    {
        println(i)
    }

    // String Datatypes , Different types of declarations
    val sen1="This is simple string" // way-1
    println(sen1)

    val sen2="""This is raw string""" // way-2
    println(sen2)

    // Type Conversion

    var numInt : Int=10
    var numLong:Long=numInt.toLong()
    println("Convert Int to Long $numLong")
    println(numLong::class.java.name) // long

    // How to Craete User define Data types

    val user=User("Sagar",21,89.0)
    user.display() // call method

}

class User(val name:String,val age:Int,val marks:Double)
{
    fun display()
    {
        println("Student Name Is :  ${this.name}")
        println("Student Age Is : ${this.age}")
        println("Student Marks Is : ${this.marks}")
    }
}