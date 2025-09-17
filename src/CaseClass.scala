package org.nashtech.tuan

// CaseClass trong Scala là một loại lớp đặc biệt được sử dụng để định nghĩa các đối tượng không có trạng thái.
// Chúng cung cấp một cách tiện lợi để định nghĩa các lớp với các thuộc tính (fields) và phương thức (methods) mà không cần phải viết nhiều mã boilerplate.
// CaseClass là một phần của ngôn ngữ lập trình Scala, cho phép bạn định nghĩa các lớp với
// các thuộc tính và phương thức, nhưng với một số tính năng bổ sung.
object CaseClass {

  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng Person
    val person1 = Person1("Alice", 30)
    val person2 = Person1("Bob", 25)

    // In thông tin của người
    println(person1) // Output: Person(Alice,30)
    println(person2) // Output: Person(Bob,25)

    // So sánh hai đối tượng
    println(person1 == person2) // Output: false

    // Sao chép đối tượng với thay đổi thuộc tính
    val person3 = person1.copy(age = 31)
    println(person3) // Output: Person(Alice,31)

    println("Name of person1: " + person1.name) // Output: Name of person1: Alice
  }
}

case class Person1(name: String, age: Int) {
  // Các thuộc tính của case class được tự động tạo getter
  // và các phương thức equals, hashCode, toString

  // Phương thức để in thông tin của người
  override def toString: String = s"Person($name,$age)"
}