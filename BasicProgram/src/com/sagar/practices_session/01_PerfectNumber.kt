package com.sagar.practices_session

fun checkPerfectNumber(num:Int)
{
    var sum:Int=0



    for(i in 1 until num step 1)
    {
        if(num%i==0)
        {
            sum+=i
        }
    }

    if(num==sum)
    {
        println("$num  is number  perfect number")
    }
    else
    {
        println("$num is not perfect number")
    }

}

fun main()
{
   try
   {
       print("Enter A Number : ")
       val num= readln().toInt();
       checkPerfectNumber(num)
   }
   catch(e:Exception)
   {
       println("Only Integer Is Valid ...!!!")
   }
}