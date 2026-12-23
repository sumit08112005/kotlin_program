abstract class dem
{
    abstract fun ABS()

    fun d()
    {
        println("here")
    }
}
class demo1 : dem()
{
    override fun ABS() {
        println("this is ")
    }

}


fun main()
{
  val b = demo1()
    b.d()
    b.ABS()
}