package com.sagar.practices_session

fun findFibonacciSeries(number:Int)
{
    var a:Int=0
    var b:Int=1;
    var c:Int=0

    for(i:Int in 1..number step 1)
    {
        print("$a ")
        c=a+b
        a=b
        b=c

    }
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        findFibonacciSeries(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}