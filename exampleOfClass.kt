open class exampleOfClass
{
    fun add()
    {
        val sum =10+23
        println("sum is "+sum)
    }
}

class ex2 : exampleOfClass()
{
    fun add1()
    {
        super.add()
        println("addition Done  ")
    }
}
fun main()
{
    val classObj = ex2()

    classObj.add1()
}