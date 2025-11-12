package com.sagar.basic_functions

fun operateOnNumbers(a:Int , b:Int , operation : (Int,Int)->Int):Int
{
    println("I Implemented Call back function")
    return operation(a,b)
}

fun greetingGenerator(name:String) : (message:String)->String
{
    // way-1
    val callback= fun(msg:String):String{
        println(msg)
        return "Hello, $name!"
    }

    //way-2
    /*
        // lambda
        val callback2={
            return "Hello, $name!"
        }
     */
    return callback
}

// login
fun validationUser(userName:String,password:String,onSuccess : ()->Unit, onError : (String)->Unit)
{
    if(userName.equals("admin") && password.equals("1234"))
    {
        onSuccess()
    }
    else
    {
        onError("Invalid credentials")
    }
}

fun main()
{
    var sum= operateOnNumbers(10,20,{
        x:Int,y:Int->x+y
    })
    println("Sum Of Two Number Is $sum")

    println("-----------------------------------")

    val resultStr= greetingGenerator("Kotlin")
    println(resultStr("Hello Sagar"))

    println("-------------------------------------")

    // Built-in higher-order funcs	map, filter, forEach, etc.

    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 } // map is a higher-order function
    println(doubled)  // Output: [2, 4, 6, 8, 10]

    val evens = numbers.filter { it % 2 == 0 } // filter is also higher-order
    println(evens)   // Output: [2, 4]

    println("----------------------------------------")

    validationUser("admin","123",{
        println("Login Successfully")
    },{
       // error-> println("Login failed: $error")
        println(it)
    })

    /*
         fun(error: String) {
         println("Login failed: $error")
        }
     */
}