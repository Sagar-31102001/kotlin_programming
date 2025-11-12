package com.sagar.condition_control_statement

import java.util.ArrayList as SubList // Creating the alias name
import java.util.HashSet

/**
typealias

->  it is for type aliasing

 * */

typealias  subSets=HashSet<String>

fun accesptValue()
{
    val set=subSets()
    set.add("A")
    set.add("B")
    set.add("C")

    // lambda
    set.forEach { str-> println(str)}


    set.forEach {
        println(it)
    }
}

fun main()
{
    /*
    * ->  'as' keyword
    * ->  it is used for type casts and create alias name.
    *
    * */

    val ob: Any = "testing"  // 'ob' is a variable of type Any, assigned a String value.
    val test = ob as String  // 'ob' is cast to a String type.
    println("$test")  // Prints the value of 'test' (which is now "testing").

    var listFruit=SubList<String>()
    listFruit.add("Mango")
    listFruit.add("Orange")
    listFruit.add("Banana")

    // Way-1
    for(i in listFruit.indices){
        println(listFruit[i])
    }
    println("------------------------------------------------")
    // Way-2
    for(fruit:String in listFruit)
    {
        println(fruit)
    }
    println("-----------------------------------------------")
    // Way-3
    listFruit.forEach {
        fruit->println(fruit)
    }
    println("----------------------------------------------")
    // Way-4
    listFruit.forEach {
        println(it)
    }

    test("sagar")

}

fun test(value: Any) {

    /**
        -> 'is' keyword

        -> checks that a value has a certain type.

        ->  is used in when expressions for the same purpose.

     */

    //var str=value as String
    //println(str.length)

    // Smart Typecasting
    // Kotlin convert types automatically if itcheck the type with 'is' keyword in if condition.
    if (value is String) {
        print("Length Of The String Is : ${value.length}")
    } else {
        print(value)
    }

}
// contravariant
interface Demo<in T>
{
    // T is only consumed never produced
}
interface Demo1<out T>
{
    // T is only  produced
}
interface Demo2<in T ,out U>
{
    // T is only consumed and U Is Produced
}
/**
 *  Note : In Function and loop () do not use val and var keyword it is CE.
 * */