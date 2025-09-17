package org.nashtech.tuan

// closures trong Scala la một hàm có thể truy cập và sử dụng các biến từ phạm vi bên ngoài của nó, ngay cả khi phạm vi đó đã kết thúc.
// Điều này cho phép hàm giữ trạng thái và sử dụng các biến bên ngoài mà không cần phải truyền chúng như tham số.
object ClosuresScala {

  private val add = (c: Int) => (a: Int, b: Int) => a + b + c
  private val cb = add(10)(3, _:Int)
  println( "Closure with two parameters: " + cb(5))
  println("Closure with one parameter: " + add(10)(5, 3))

  private var number = 10
  private val multiplyBy = (x: Int) => {
    number *= x
  }

  def main(args: Array[String]): Unit = {
    println("Initial number: " + number) // Output: 10
    multiplyBy(2)
    println("After multiplying by 2: " + number) // Output: 20
    multiplyBy(3)
    println("After multiplying by 3: " + number) // Output: 60
  }
}
