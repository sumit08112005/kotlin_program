interface Idemo
{
    val c : String

    fun start()

    fun stop()
    {
        println("This is Interface")
    }
}
class first : Idemo{
    override val c: String = "this is calling Interface"
    override fun start() {
        println("Start Interface")
    }
}
fun main()
{
    val c = first()
    c.start()
    c.stop()
}