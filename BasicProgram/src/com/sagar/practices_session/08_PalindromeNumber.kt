package com.sagar.practices_session

fun checkPalindromeNumber(number:Int)
{
    var sum:Int=0
    var temp:Int=number

    while(temp!=0)
    {
        var rem:Int=temp%10;
        sum=sum*10+rem
        temp/=10
    }

    if(sum==number)
    {
        println("This Is Palindrome Number")
    }
    else
    {
        println("This Is Not Palindrome Number")
    }
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        checkPalindromeNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}