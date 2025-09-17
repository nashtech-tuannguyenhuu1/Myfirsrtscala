package org.nashtech.tuan

// AuxilliaryConstructors trong Scala là một tính năng cho phép bạn định nghĩa các hàm khởi tạo phụ (auxiliary constructors)
// trong một lớp. Điều này cho phép bạn tạo các đối tượng của lớp với các tham số khác nhau mà không cần phải định nghĩa nhiều lớp khác nhau.
// Auxilliary constructors thường được sử dụng để cung cấp các cách khởi tạo khác nhau cho một lớp, giúp tăng tính linh hoạt và tái sử dụng mã.
// Chúng có thể được sử dụng để khởi tạo các đối tượng với các giá trị mặc định hoặc để cung cấp các cách khởi tạo khác nhau cho
// các trường hợp sử dụng khác nhau.
object AuxilliaryConstructors {
  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng Person với hàm khởi tạo chính
    val person1 = new Person3("Alice", 30)
    person1.printInfo() // Output: Name: Alice, Age: 30

    // Tạo một đối tượng Person với hàm khởi tạo phụ
    val person2 = new Person3("Bob")
    person2.printInfo() // Output: Name: Bob, Age: 0 (tuổi mặc định là 0)
  }
}

class Person3(val name: String, val age: Int) {
  // Hàm khởi tạo phụ với một tham số duy nhất
  def this(name: String) = {
    this(name, 3) // Gọi hàm khởi tạo chính với tuổi mặc định là 0
  }

  def this() = {
    this("Unknown", 0) // Gọi hàm khởi tạo chính với tên mặc định là "Unknown" và tuổi mặc định là 0
  }

  // Phương thức để in thông tin của người
  def printInfo(): Unit = {
    println(s"Name: $name, Age: $age")
  }
}
