package com.sagar.oops

// Abstract class
abstract class Animals(val name: String) {

    // Abstract method (must be implemented by subclasses)
    abstract fun makeSound()

    // Concrete method (can be used as-is)
    fun eat() {
        println("$name is eating.")
    }
}
// Subclass Dog
class Dog(name: String) : Animals(name) {

    override fun makeSound() {

        println("$name says: Woof!")
    }
}

fun main()
{
    var animal:Animals

    println("----------------------------------")
    animal=Dog("dog")
    animal.makeSound()
    animal.eat()
    println("---------------------------------")
}