fun main()
{
    val arr = arrayOf(1, 2, 3, 4, 5, 6)
    var even = 0
    var odd = 0

    for (n in arr)
    {
        if(n % 2 == 0)
        {
            even++
        }
        else
        {
            odd++
        }
    }
    println("Even Numbers: $even")
    println("Odd Numbers: $odd")
}