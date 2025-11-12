package com.sagar.practices_session

fun checkStrongNumber(number:Int) // 145
{
    var rem:Int=0
    var sum:Int=0
    var temp=number


    while(temp!=0)
    {
        var fact:Int=1

        rem=temp%10

        for(i :Int in 1..rem step 1)
        {
            fact *= i
        }

        sum=sum+fact
        temp/=10
    }

    println("Sum Is $sum")

    if(number==sum)
    {
        println("This Is Strong Number")
    }
    else
    {
        println("This Is Not Strong Number")
    }

}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        checkStrongNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}