package com.sagar.practices_session

fun reverseNumber(number:Int) : Int
{
    var sum:Int=0
    var temp:Int=number

    while(temp!=0)
    {
        var rem:Int=temp%10;
        sum=sum*10+rem
        temp/=10
    }

    return  sum
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        val rev=reverseNumber(num)

        println("Given Number $num After Reverse Number $rev")
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}