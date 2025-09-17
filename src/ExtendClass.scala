package org.nashtech.tuan

// ExtendClass trong Scala là một tính năng cho phép bạn tạo ra các lớp con từ một lớp cha,
// cho phép tái sử dụng mã và mở rộng chức năng của lớp cha. Khi bạn
// mở rộng một lớp, lớp con sẽ kế thừa tất cả các thuộc tính và phương thức của lớp cha,
// và bạn có thể thêm các thuộc tính và phương thức mới hoặc ghi đè các phương
// thức đã có trong lớp cha.
object ExtendClass {

  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng của lớp con
    val dog = new Dog("Buddy", 5)
    dog.bark() // Output: Buddy barks!
    dog.printInfo() // Output: Name: Buddy, Age: 5

    // Tạo một đối tượng của lớp cha
    val animal = new Animal("Generic Animal")
    animal.printInfo() // Output: Name: Generic Animal
  }
}

class Animal(val name: String) {
  // Phương thức để in thông tin của động vật
  def printInfo(): Unit = {
    println(s"Name: $name")
  }
}

class Dog(str: String, i: Int) extends Animal(str) {
  // Thuộc tính riêng của lớp con
  val age: Int = i

  // Phương thức riêng của lớp con
  def bark(): Unit = {
    println(s"$name barks!")
  }

  // Ghi đè phương thức printInfo từ lớp cha
  override def printInfo(): Unit = {
    println(s"Name: $name, Age: $age")
  }
}
