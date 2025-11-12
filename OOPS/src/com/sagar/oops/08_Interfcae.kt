package com.sagar.oops

open class BaseClass {
    fun baseMethod() {
        println("BaseClass method")
    }
}

interface ExtraBehavior {
    fun extraMethod() {
        println("Extra behavior from interface")
    }
}

class MyClass : BaseClass(), ExtraBehavior{

}

fun main() {
    val obj = MyClass()
    obj.baseMethod()
    obj.extraMethod()
}

interface A {
    val x:Int
    fun greet() {
        println("Hello from A")
    }
}

interface B {
    fun greet() {
        println("Hello from B")
    }
}

// Class implementing both interfaces
class MyClasses : A, B {

    override val x:Int=10

    // Must override greet() because of ambiguity
    override fun greet() {
        println("Hello from MyClass")
        super<A>.greet()  // Call A's version
        super<B>.greet()  // Call B's version
    }
}
