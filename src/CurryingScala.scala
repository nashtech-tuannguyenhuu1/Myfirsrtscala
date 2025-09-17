package org.nashtech.tuan

// kieu nhu co the truyen doi so lan luot
// Currying trong Scala la mot ky thuat cho phep ta tao ra mot ham
// nhieu tham so, trong do moi tham so duoc truyen vao mot cach lan
// luot. Ky thuat nay giup ta tao ra cac ham con voi mot so
// tham so da duoc cung cap truoc, giup viec tao ra cac ham
// phuc tap tro nen don gian hon va de dang hon trong viec su dung.
// Currying cung cap mot cach de tao ra cac ham con voi mot so
// tham so da duoc cung cap truoc, giup viec tao ra cac ham
// phuc tap tro nen don gian hon va de dang hon trong viec su dung.
object CurryingScala {

  private def addCurried(x: Int) = (y: Int, g: Int) => {
    x + y
  }

  private def addThreeNumbers(x: Int)(y: Int)(z: Int): Int = x + y + z

  def main(args: Array[String]): Unit = {
    println("Currying Example-----------------------------------------------------------------")
    val add = addCurried(10)(20, 23)
    println(s"Result of curried addition: $add") // Output: Result of curried addition: 30
    println("-----------------------------------------------------------------")

    val sum = addCurried(30);
    println(sum(39, 32))

    // Curried function
    val addTwoAndThree = addThreeNumbers(2)(3) _
    println(addTwoAndThree(4)) // Output: 9

  }
}
