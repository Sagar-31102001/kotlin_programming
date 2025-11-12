package com.sagar.practices_session

fun checkAmstrongNumber(number: Int) // 153
{
    var temp:Int=number
    var sum:Int=0

    while(temp!=0)
    {
        var rem=temp%10

        var cube=rem * rem * rem

        sum=sum+cube

        temp/=10

    }

    if(sum==number)
    {
        println("This is amstrong number")
    }
    else
    {
        println("This is Not amstrong number")
    }
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        checkAmstrongNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}