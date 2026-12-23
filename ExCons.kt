
open class a(var name: String)
{
    fun start()
    {
        println("Name is $name")
    }
}
class a1(var name1: String ): a(name1)
{
    fun run()
    {
        println("Running $name1")
    }
}

fun main()
{
    val c = a1("demo")
    c.run()
    c.start()
}