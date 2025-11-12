package com.sagar.practices_session

fun checkPrimeNumber(number: Int)
{
    var cnt:Int=0

    for(i:Int in 1..number step 1)
    {
        if(number%i==0)
        {
            cnt++;
        }
    }

    if(cnt==2)
    {
        println("This Is Prime Number")
    }
    else
    {
        println("This Is Not Prime Number")
    }
}
fun main()
{
    try
    {
        print("Enter A Number : ")
        val num= readln().toInt();
        checkPrimeNumber(num)
    }
    catch(e:Exception)
    {
        println("Only Integer Is Valid ...!!!")
    }
}