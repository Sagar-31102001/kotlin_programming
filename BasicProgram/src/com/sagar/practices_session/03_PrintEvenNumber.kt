package com.sagar.practices_session

fun printEvenNumber(number :Int)
{
    var i:Int=1

    while(i<=number)
    {
        if(i%2==0)
        {
            println("Even Number Is : $i")
        }
        i++;
    }
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        printEvenNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}