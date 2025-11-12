package com.sagar.null_safety

fun main()
{
    var name : String ="Ram"
    println("User Name Is : ${name}")
   // name=null // Compilation error  // By default, Kotlin doesn't allow variables to be null:

    // Solution Is :

    var name1:String? ="Sagar"
    println("User Name Is ${name1}")
    name1=null // now null allowed

    println("Username Is : ${name1}")

    // Safe Call Operator (?.)
   val len= name1?.length // Returns length if name is not null, else null
    println("Length Of User Name : ${len}")

    // Elvis Operator (?:)
    val length = name1?.length ?: 0 // If name is null, length will be 0
    println(length)

    // Safe Casting (as?) -> Safely casts an object to a type or returns null if it’s not possible:
    val obj: Any = "Kotlin"
    val str: String? = obj as? String // ✅ Safe cast

    // let Function
    //Executes a block only if the variable is not null:
    var name_var:String?="Sit"
    name_var?.let {
        println("Name length: ${it.length}")
    }
}