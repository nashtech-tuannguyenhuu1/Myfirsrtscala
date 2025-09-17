package org.nashtech.tuan

// MatchExpressions trong Scala la mot cau truc dieu khien
// cho phep ban so sanh mot gia tri voi mot loat cac gia tri hoac mau khac nhau va thuc hien cac hanh dong tuong ung duoc dinh nghia cho moi truong hop.
object MatchExpressions {
  def main(args: Array[String]): Unit = {
    val age = "30"
    age match {
      case "18" => println("You are 18 years old.")
      case "30" => println("You are 30 years old.")
      case _ => println("You are neither 18 nor 30 years old.")
    }

    val result = age match {
      case "20" => age
      case "30" => age
      case _ => "default"
    }
    println(s"Result: $result") // Output: Result: 30

    val i = 7
    i match {
      case 1 | 2 | 3 => println("i is 1, 2, or 3");
      case 4 | 5 | 6 => println("i is 4, 5, or 6");
      case 7 => println("i is 7");
    }
  }
}
