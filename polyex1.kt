open class polyex1
{
    open fun add(a:Int,b:Int)
    {
        println(a+b)
    }

}
class b : polyex1()
{
   override fun add(a:Int,b:Int)
    {
        println(a+80)
    }
}
fun main()
{
    val polyex1 = b()
    polyex1.add(10,20)


}