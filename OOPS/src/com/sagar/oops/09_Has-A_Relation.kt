    package com.sagar.oops

    class Engine {
        fun start() {
            println("Engine started")
        }
    }

    // primary constructor
    class Cars(private val engine: Engine) { // HAS_A Relation
        fun drive() {
            engine.start()
            println("Car is driving")
        }
    }

    fun main() {
        val engine = Engine()
        val car = Cars(engine)
        car.drive()
    }
