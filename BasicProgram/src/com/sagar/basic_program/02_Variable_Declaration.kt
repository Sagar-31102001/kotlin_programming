package com.sagar.basic_program

fun main()
{
    // one way variable declaration

    var name ="Sagar"  // mutable
    val college="NIST" // Immutable

    println("User Name Is "+name) // string concatenation way-1
    println("College Name Is $college ") // String template

    println("----------------------------------------------")
    // Another way variable declaration

    var age:Int=21
    val marks:Double =89.0
    println("Person Age Is $age")
    println ("Student Marks $marks")

    // here we try to modify the variable modification

    name="Ram" // It is allowed because 'var' keyword is mutable

    // college="KIT" // It is not allowed because 'val' keyword is immutable -> C.E

}