package org.nashtech.tuan

// Companion object trong Scala là một đối tượng đặc biệt được định nghĩa trong cùng một tệp với lớp tương ứng.
// Nó có thể chứa các phương thức và thuộc tính tĩnh, và có thể truy cập
// vào các thành viên riêng tư của lớp đó.
object CompanionObject {

  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng của lớp Person
    val person = Person5("Alice", 30)

    // Gọi phương thức tĩnh từ companion object
    Person5.printGreeting(person.name) // Output: Hello, Alice!

    // Gọi phương thức không tĩnh từ đối tượng person
    person.printInfo() // Output: Name: Alice, Age: 30

  }
}

// Class chứa logic cho đối tượng, object chứa logic dùng chung.
class Person5(val name: String, val age: Int) {
  // Phương thức để in thông tin của người
  def printInfo(): Unit = {
    println(s"Name: $name, Age: $age")
  }
}

object Person5 extends Person5("Default", 0) {
  // Companion object có thể chứa các phương thức và thuộc tính tĩnh
  // Ví dụ: phương thức để in lời chào
  def printGreeting(name: String): Unit = {
    println(s"Hello, $name!")
  }

  // apply là một phương thức tĩnh để tạo đối tượng Person5
  // Nó cho phép bạn tạo đối tượng mà không cần sử dụng từ khóa new
  // Ví dụ: Person5("Alice", 30) sẽ tạo một đối tượng Person5 với tên "Alice" và tuổi 30
  // Đây là một cách tiện lợi để tạo đối tượng mà không cần phải sử dụng từ khóa `new`.
  // Phương thức apply sẽ được gọi khi bạn sử dụng cú pháp Person5("Alice", 30)
  // thay vì Person5.apply("Alice", 30).
  // Điều này giúp làm cho mã ngắn gọn và dễ đọc hơn.
  // apply là một phương thức tĩnh, nó có thể được gọi mà không cần tạo
  // một đối tượng của companion object.
  // Bạn có thể sử dụng apply để tạo các đối tượng của lớp Person5 một cách
  // ngắn gọn và dễ đọc hơn.
  def apply(name: String, age: Int): Person5 = {
    new Person5(name, age)
  }
}