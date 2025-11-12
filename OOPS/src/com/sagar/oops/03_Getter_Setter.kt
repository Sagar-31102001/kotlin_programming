package com.sagar.oops

class User
{
    var userId:String="Default"
    get()
    {
       return field;
    }
    set(value)
    {
        if(value.length==0)
        {
            throw ArithmeticException("Enter Valid Value for varibale")
        }
        field=value;
    }

    // getter and setter
    var userName="Dummy"
        get(){
            return field
        }
        set(value)
        {
            field=value
        }
}
fun main()
{
    val user=User()

    println("The User Id : ${user.userId}")
    println("--------------------------")
    user.userId="Sagar2349"
    println("The User Id : ${user.userId}")
}