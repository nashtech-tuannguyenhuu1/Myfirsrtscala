package org.nashtech.tuan

// AbstractClassScala trong Scala là một lớp trừu tượng, không thể khởi tạo trực tiếp.
// Nó được sử dụng để định nghĩa các phương thức và thuộc tính mà các lớp con phải
// triển khai. AbstractClassScala cung cấp một cách để định nghĩa các phương thức
// và thuộc tính chung mà các lớp con có thể kế thừa và tùy chỉnh.
// Các lớp con phải triển khai các phương thức trừu tượng được định nghĩa trong
// AbstractClassScala để có thể sử dụng chúng. Điều này giúp tạo ra một cấu trúc
// linh hoạt và có thể mở rộng cho các lớp con, đồng thời đảm bảo rằng các
object AbstractClassScala {
  def main(args: Array[String]): Unit = {
    // Tạo một đối tượng Dog2
    val dog = new Dog2("Buddy", 5)

    // Gọi phương thức makeSound
    dog.makeSound() // Output: Buddy barks!
    dog.abc(2)
    println(dog.ab)

    // In thông tin của Dog2
    println(s"Dog's name: ${dog.name}, age: ${dog.age}") // Output: Dog's name: Buddy, age: 5
  }
}
abstract class Animal2(val name: String, val age: Int) {
  // Phương thức trừu tượng để các lớp con phải triển khai
  def makeSound(): Unit

  def abc(i: Int): Unit = {
    println(s"Animal $name makes sound with value: $i")
  }

  val ab:String // Thuộc tính trừu tượng, các lớp con phải cung cấp giá trị cụ thể
  val abc2: Int = 1 // Thuộc tính đã được khởi tạo với giá trị mặc định
}

class Dog2(str: String, i: Int) extends Animal2(str, i) {
  // Triển khai thuộc tính trừu tượng2
  override val ab: String = "Dog's abstract value"
  // Triển khai phương thức makeSound cho Dog
  override def makeSound(): Unit = {
    println(s"$name barks!")
  }
}