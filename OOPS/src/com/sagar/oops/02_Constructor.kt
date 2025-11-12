package com.sagar.oops

// primary constructor
class Car constructor(
                      var name:String ,
                      var model:String,
                      var color: String
    )
{
    init{
        println("This Is init block")
    }

    fun getInformations()
    {
        println("Car Details : -> name $name , model $model , color $color")
    }
    init{
        println("This Is Second Init Block")
    }
}

// primary constructor and with default value , here constructor keyword also optional
class AddOperation constructor(var num:Int=100,var num1:Int=200)
{
    // primary constructor with initializer block
    init{
        println("Sum Of Two Number Is : ${num+num1}")
    }
}

// Secondary Constructor Example
class Employee
{
    // instance variable
    var id:Int;
    var name:String;
    var salary:Double;

    init {
        id=0
        name=""
        salary=0.0
    }
    // Secondary Constructor
    constructor()
    {
        println("Zero- Argumemnt Constructor")
    }

    // Secondary Constructor
    constructor(emp_id:Int , emp_name:String)
    {
        this.id = emp_id
        this.name = emp_name
        print("Employee id is: $id, ")
        println("Employee name: $name")
        println()
    }

    // Secondary Constructor
    constructor (emp_id : Int, emp_name: String ,emp_salary : Double):this() // current class constructor call
    {

       this.id = emp_id
        this.name= emp_name
       this.salary= emp_salary
        print("Employee id is: $id, ")
        print("Employee name: $name, ")
        println("Employee name: $salary")
    }


    // Above Constructor are constructor overloading
    fun getEmpDetails()
    {
        println("Emp Id : ${this.id} , Emp Name : ${this.name} , Emp Salary : ${this.salary}")
    }
}

fun main()
{
    var car=Car("Tata Nexnon","Ev202","Dark");
    car.getInformations()

    println("------------------------------------")

    AddOperation(10,20)

    println("-----------------------------------")

    AddOperation()

    println("------------------------------------")

    var emp=Employee(101,"Ram",9100.0)
    emp.getEmpDetails()
}