package org.nashtech.tuan

// StringScala.scala
// String trong Scala là một kiểu dữ liệu đại diện cho chuỗi ký tự.
// Nó được sử dụng để lưu trữ và xử lý các chuỗi văn bản.
object StringScala {

  def main(args: Array[String]): Unit = {
    val name = "Tuan"
    val age = 30

    println(name + " is " + age + " years old.")
    println(s"$name is $age years old.")
    println(f"$name%s is $age%d years old.")
    println(raw"$name is $age years old.")
    println(s"Hello, $name! You are ${age + 1} years old next year.")
    println(s"Hello \nworld")
    println(raw"Hello \nworld")
    println(name.concat(" is ").concat(age.toString).concat(" years old.")) // Using concat method
    println(name.length)
  }

}
