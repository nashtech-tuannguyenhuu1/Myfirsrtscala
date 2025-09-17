package org.nashtech.tuan

// UnapplyScala.scala
// Unapply trong Scala là một phương thức đặc biệt được sử dụng trong quá trình pattern matching
// để trích xuất các giá trị từ một đối tượng. Nó thường được sử dụng trong
// các đối tượng case class để cho phép bạn truy cập các thành phần của đối tượng một
// cách dễ dàng hơn. Unapply là một phương thức tĩnh (static method) và
// thường được định nghĩa trong companion object của case class.
object UnapplyScala {

  def main(args: Array[String]): Unit = {
    // Định nghĩa một case class
    case class Person(name: String, age: Int)

    // Định nghĩa companion object với phương thức unapply
    object Person {
      def unapply(person: Person): Option[(String, Int)] = Some((person.name, person.age))
    }

    // Tạo một đối tượng Person
    val person = Person("Tuan", 30)

    // Sử dụng pattern matching với unapply
    person match {
      case Person(name, age) => println(s"Name: $name, Age: $age") // Output: Name: Tuan, Age: 30
      case _ => println("Unknown person")
    }


    // even if we don't define unapply method, Scala will automatically generate it for case classes
    val anotherPerson = Person("Alice", 25)
    anotherPerson match {
      case Person(name, age) => println(s"Name: $name, Age: $age") // Output: Name: Alice, Age: 25
      case _ => println("Unknown person")
    }

    class Even(val number: Int)

    object Even {
      def unapply(x: Int): Option[Int] = if (x % 2 == 0) Some(x) else None
    }

    val x = 8

    x match {
      case Even(n) => println(s"$n is even")
      case _       => println("Odd")
    }

    // Pattern match kết hợp type + value
    def matchType(x: Any) = x match {
      case s: String       => println(s"String: $s")
      case i: Int if i > 0 => println(s"Positive Int: $i")
      case _               => println("Other")
    }
  }
}
