package org.nashtech.tuan

// ClassesScala trong Scala là một phần của ngôn ngữ lập trình Scala, cho phép bạn định nghĩa các lớp và đối tượng.
// Classes trong Scala là một cấu trúc dữ liệu cho phép bạn định nghĩa các đối tượng
// với các thuộc tính (fields) và phương thức (methods). Chúng cung cấp một
// cách để tổ chức mã và tạo ra các đối tượng có thể tương tác với nhau.

// can dinh nghia getter va setter cho cac thuoc tinh
// ClassesScala cung cấp một cách tiện lợi để định nghĩa các lớp với các thuộc tính và
// phương thức mà không cần phải viết nhiều mã boilerplate. Chúng cũng hỗ trợ
// các tính năng như kế thừa, đa hình và đóng gói, giúp bạn xây dựng các ứng dụng phức tạp một cách dễ dàng hơn.
object ClassesScala {

  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng Person
    val person1 = new Person("Alice", 30)
    val person2 = new Person("Bob", 25)

    // In thông tin của người
    person1.printInfo() // Output: Name: Alice, Age: 30
    person2.printInfo() // Output: Name: Bob, Age: 25

    println(person2.name) // Output: Bob

    // Thêm các phương thức khác nếu cần thiết
  }
}

class Person(val name: String, val age: Int) {
  // Phương thức để in thông tin của người
  def printInfo(): Unit = {
    println(s"Name: $name, Age: $age")
  }
}