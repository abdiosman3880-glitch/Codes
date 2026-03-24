fun main()
{
    print("Enter student marks: ")
    val marks = readLine()!!.toInt()

    if(marks > 100)
    {
        println("Invalid Mark!!! Please Enter Marks Within Range [0 - 100]")
    }
    else if(marks >= 70 && marks <= 100)
    {
        println("A")
    }
    else if(marks >=60 && marks <= 69)
    {
        println("B")
    }
    else if(marks >=50 && marks <= 59)
    {
        println("C")
    }
    else if(marks >=40 && marks <= 49)
    {
        println("D")
    }
    else
    {
        println("FAIL")
    }
}