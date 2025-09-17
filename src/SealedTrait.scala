package org.nashtech.tuan

// SealedTrait.scala
// SealedTrait trong Scala là một trait được sử dụng để định nghĩa một tập hợp các lớp con có thể kế thừa.
// Nó cho phép bạn giới hạn các lớp con có thể kế thừa từ trait này trong
// cùng một tệp nguồn, giúp đảm bảo tính toàn vẹn của kiểu dữ liệu.
// SealedTrait thường được sử dụng trong các mô hình dữ liệu phức tạp,
// nơi bạn muốn kiểm soát các lớp con có thể được tạo ra và sử dụng.
object SealedTrait {

  // Định nghĩa một sealed trait
  sealed trait Shape

  // Định nghĩa các lớp con của sealed trait
  case class Circle(radius: Double) extends Shape
  case class Rectangle(width: Double, height: Double) extends Shape
  case class Triangle(base: Double, height: Double) extends Shape

  // Hàm để tính diện tích của hình
  def area(shape: Shape): Double = shape match {
    case Circle(radius) => Math.PI * radius * radius
    case Rectangle(width, height) => width * height
    case Triangle(base, height) => 0.5 * base * height
  }

  def main(args: Array[String]): Unit = {
    val circle = Circle(5)
    val rectangle = Rectangle(4, 6)
    val triangle = Triangle(3, 4)

    println(s"Area of Circle: ${area(circle)}")
    println(s"Area of Rectangle: ${area(rectangle)}")
    println(s"Area of Triangle: ${area(triangle)}")
  }
}
