package org.nashtech.tuan

// PartiallyAppliedFunctions trong Scala cho phep ban tao ra mot ham
// ma chi can truyen mot so tham so, trong khi cac tham
// so con lai se duoc truyen vao sau. Dieu nay giup ta tao ra
// cac ham co the duoc su dung lai mot cach linh hoat, va cung cap
// mot cach de tao ra cac ham moi tu nhung ham da ton tai.
object PartiallyAppliedFunctions {

  private def add(x: Int, y: Int): Int = x + y

  private def addWithDefault(x: Int, y: Int = 10): Int = x + y

  def main(args: Array[String]): Unit = {

    // Partially applied function
    val addFive = add(5, _: Int)
    println(addFive(10)) // Output: 15

    // Function with default parameter
    val addWithDefaultValue2 = addWithDefault(5, _:Int)
    println(addWithDefaultValue2(20)) // Output: 25
  }
}
