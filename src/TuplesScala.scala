package org.nashtech.tuan

// tuples trong Scala là một cấu trúc dữ liệu cho phép lưu trữ nhiều giá trị khác nhau trong cùng một biến.
// Chúng có thể chứa các phần tử với kiểu dữ liệu khác nhau và thường được sử dụng để nhóm các giá trị liên quan với nhau.
object TuplesScala {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một tuple với các phần tử khác nhau
    val tuple1 = (1, "Hello", 3.14)
    val tu5 = (1, "Hello", 3.14)
    println(s"Tuple 1: $tuple1") // Output: Tuple 1: (1,Hello,3.14)

    // Truy cập các phần tử trong tuple
    println(s"First element: ${tuple1._1}") // Output: First element: 1
    println(s"Second element: ${tuple1._2}") // Output: Second element: Hello
    println(s"Third element: ${tuple1._3}") // Output: Third element: 3.14

    // Khởi tạo một tuple với nhiều phần tử
    val tuple2 = Tuple4(2, "World", true, 42)
    println(s"Tuple 2: $tuple2") // Output: Tuple 2: (2,World,true,42)

    tuple2.productIterator.foreach { element =>
      println(s"Element: $element") // Output: Element: 2, Element: World, Element: true, Element: 42
    }

    println(tu5 == tuple1) // Output: true, because they have the same elements
  }


}
