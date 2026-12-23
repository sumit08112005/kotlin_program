fun main()
{
    try {
        val a:Int = 10
        val b:Int = 0
        val c: Float = a/b

        print(c)
    }catch (ex: ArithmeticException)
    {
        println(ex.message)
    }

}