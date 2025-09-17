package org.nashtech.tuan


// HigherOrderFunctions trong Scala la mot khia niem cho phep ban truyen mot ham (hoac mot doi tuong co the goi) vao mot ham khac nhu mot tham so
// hoac tra ve mot ham. Dieu nay giup ta tao ra cac ham phuc tap hon,
// cho phep ta tao ra cac ham tuong tac voi nhau mot cach linh hoat
// va tao ra cac ham co the duoc su dung lai trong nhieu truong hop khac nhau.
object HigherOrderFunctions {

  private def math(x: Double, y:Double, z: Double, f: (Double, Double) => Double): Double = {
    f(f(x, y), z)
  }

  private def fly(x: String, y: String = "default", g: (String, String) => String) : String = {
    g(x, y)
  }

  private def abc(x: String, y: Int): (String, Int) = {
    (x, y)
  }

  def main(args: Array[String]): Unit = {
    println(math(10, 20, 15, (x, y) => x max y))
    println(math(11, 22, 16, (a, y) => a max y))
  }

  val (x, y) = abc("Hello", 10)
  println(s"Tuple: ${x}, ${y}")
}
