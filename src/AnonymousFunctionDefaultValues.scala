package org.nashtech.tuan

// Anonymous functions trong scala la nhung ham khong co ten,
// duoc su dung de truyen vao cac ham khac nhu mot tham so.
// Anonymous functions co the co tham so va gia tri mac dinh cho cac tham so do.
// Anonymous functions cung co the su dung cac bien ben ngoai (closures) va co the duoc truyen vao
object AnonymousFunctionDefaultValues {

  object Math {
    def +(x: Int, y: Int = 0): Int = x + y

    def **(x: Int) : Int = x * x
  }

  private def print(x: Int, y: Int = 0): Unit = {
    println(x+y)
  }

  // Anonymous function with default values la ky tu dai dien
  def main(args: Array[String]): Unit = {

    val add2 = (x1: Int, y1: Int) => x1 + y1 // Anonymous function with default value for y
    println(add2(10, 20)) // Output: 30

    print(100, 200);
    print(100);
    println(Math + (100, 200))
    println(Math + (100))
    println(Math.**(10))

    val add = (x: Int, y: Int, z:String) => x + y

    val partialFunction = add(_:Int, 30, _:String) // Partial function with default value for y
    println(add(10, 20, "test")) // Output: 30
    println(partialFunction(30, "ab")) // Output: 40
    val c = partialFunction(30, _:String) // Partial function with default value for y
    println(c("test")) // Output: 60

  }
}
