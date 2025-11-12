package com.sagar.condition_control_statement

fun main()
{
    print("Enter A Day Number : ")
    val day= readln().toInt()

    when(day)
    {
        1->{
            println("Sunday")
        }
        2->{
            println("Monday")
        }
        3->{
            println("Tuseday")
        }
        4->{
            println("Wednesday")
        }
        5->{
            println("Thursday")
        }
        6->{
            println("Friday")
        }
        7->{
            println("Saturday")
        }
        else->{
            println("Invlaid")
        }
    }
}