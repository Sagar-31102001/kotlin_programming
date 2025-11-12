package com.sagar.condition_control_statement

fun determineGrade(marks: Int): Char  // return type of the function
{
    return when (marks) {
        in 91..100 -> {
            'A'
        }
        in 81..90 -> 'B'
        in 71..80 -> 'C'
        in 61..70 -> 'D'
        in 51..60 -> 'F'
        else -> 'F' // This covers marks below 51 (failure case)
    }
}

fun main()
{
    val ch= determineGrade(89)
    println("The Student Grade Is : $ch")
}