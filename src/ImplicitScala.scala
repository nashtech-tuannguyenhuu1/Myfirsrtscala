package org.nashtech.tuan

// Implicit trong Scala là một tính năng mạnh mẽ cho phép bạn định nghĩa các giá trị hoặc phương thức có thể được sử dụng tự động
// mà không cần phải chỉ định rõ ràng. Điều này giúp giảm bớt mã lặp và làm cho mã trở nên ngắn gọn hơn.
// Implicit có thể được sử dụng để định nghĩa các chuyển đổi kiểu (implicit conversions), cung cấp các giá trị mặc định (
// implicit parameters) hoặc để định nghĩa các phương thức mở rộng (implicit classes).
object ImplicitScala {
  // Hàm sử dụng implicit parameter
  def multiply(x: Int)(implicit multiplier: Int): Int = {
    x * multiplier
  }

  def main(args: Array[String]): Unit = {
    // Sử dụng implicit để chuyển đổi kiểu
    implicit val defaultMultiplier: Int = 2

    // Gọi hàm với giá trị mặc định
    println(multiply(5)) // Output: 10

    // Sử dụng implicit class để mở rộng String
    import StringImplicits._
    println("Hello".toUpperCaseWithExclamation) // Output: HELLO!

    //Khi bạn viết "Hello".toUpperCaseWithExclamation, Scala sẽ:
    //Thấy String không có method toUpperCaseWithExclamation.
    //Tìm trong scope có implicit class nào nhận String không → có RichString.
    //Tự động chuyển "Hello" thành new RichString("Hello").
    //Gọi toUpperCaseWithExclamation.
  }

  // Implicit class để mở rộng String
  object StringImplicits {
    implicit class RichString2(str: String) {
      def toUpperCaseWithExclamation: String = str.toUpperCase + "!"
    }
  }

  // Implicit conversion example
  implicit def intToString3(x: Int): String = x.toString
  // Hàm sử dụng implicit conversion
  private def printString(x: String, g: Int): Unit = {
    println(s"String value: $x" + s" with additional int: $g")
  }
  // Sử dụng implicit conversion
  printString(42, 2) // Output: String value: 42
}
