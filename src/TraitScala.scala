package org.nashtech.tuan

// Trait trong Scala là một khái niệm tương tự như interface trong Java, nhưng với một số tính năng bổ sung.
// Trait cho phép bạn định nghĩa các phương thức và thuộc tính mà không cần phải cung cấp
// một triển khai cụ thể. Các lớp có thể kế thừa từ nhiều trait, cho phép tái sử dụng mã một cách linh hoạt.
// Trait thường được sử dụng để định nghĩa các hành vi chung mà có thể được chia sẻ giữa các lớp khác nhau.
// Chúng có thể chứa các phương thức trừu tượng (không có triển khai) và các phương thức đã được
// triển khai sẵn. Trait cũng có thể chứa các thuộc tính và có thể được sử
// dụng để mở rộng các lớp hiện có mà không cần phải sử dụng kế thừa đơn
// hoặc đa kế thừa.
object TraitScala {

    def main(args: Array[String]): Unit = {
        // Tạo một đối tượng Dog
        val dog = new Dog4("Buddy", 5)

        // Gọi phương thức makeSound
        dog.makeSound() // Output: Buddy barks!

        // In thông tin của Dog
        println(s"Dog's name: ${dog.name}, age: ${dog.age}") // Output: Dog's name: Buddy, age: 5
    }
}

trait Animal4 {
  // Phương thức trừu tượng để các lớp con phải triển khai
  def makeSound(): Unit

  // Phương thức đã được triển khai sẵn
  def info(): String = "This is an animal."
  val ab:String // Thuộc tính trừu tượng, các lớp con phải cung cấp giá trị cụ thể
  val abc: Int = 1 // Thuộc tính đã được khởi tạo với giá trị mặc định
}

abstract class Animal5(val name1: String, val age1: Int) extends Animal4 {
    // Phương thức trừu tượng để các lớp con phải triển khai
    def makeSound2(): Unit

}

class Dog4(val name: String, val age: Int) extends Animal5(name, age) with Animal4 {
    // Triển khai phương thức makeSound cho Dog
    override def makeSound(): Unit = {
        println(s"$name barks!")
    }

    // Phương thức để in thông tin của Dog
    def printInfo(): Unit = {
        println(s"Dog's name: $name, age: $age")
    }

  override val ab: String = "Dog's abstract value"

  override def makeSound2(): Unit = {
    println(s"$name makes sound!")
  }
}
