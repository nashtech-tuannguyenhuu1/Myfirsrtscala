package org.nashtech.tuan

// EnumScala trong Scala la mot kieu du lieu danh sach cac gia tri co dinh,
// cho phep ta dinh nghia mot tap hop cac gia tri co the su dung
// nhu mot kieu du lieu. EnumScala cung cap mot cach de tao ra
// cac gia tri co dinh, giup viec tao ra cac ham va doi tu
// tuong tac voi cac gia tri do mot cach don gian hon.
object EnumScala {
   def main(args: Array[String]): Unit = {
      // Define an enumeration for days of the week
      object DayOfWeek extends Enumeration {
        val Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday = Value
      }

      // Accessing enumeration values
      println(s"First day of the week: ${DayOfWeek.Monday}") // Output: First day of the week: Monday

      // Iterating through enumeration values
      println("Days of the week:")
      for (day <- DayOfWeek.values) {
        println(day)
      }

      // Using enumeration in a match expression
      val today = DayOfWeek.Wednesday
      today match {
        case DayOfWeek.Monday => println("It's Monday!")
        case DayOfWeek.Tuesday => println("It's Tuesday!")
        case DayOfWeek.Wednesday => println("It's Wednesday!")
        case _ => println("It's another day!")
      }
  }
}
