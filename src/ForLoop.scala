package org.nashtech.tuan

// ForLoop trong Scala là một cấu trúc lặp cho phép bạn lặp qua các tập hợp dữ liệu như danh sách, mảng, hoặc các dãy số.
// Nó cung cấp một cách tiện lợi để thực hiện các thao tác trên từng phần tử của tập hợp mà không cần phải sử dụng các vòng lặp truyền thống như while hay do-while
// ForLoop trong Scala có cú pháp rõ ràng và dễ đọc, giúp bạn dễ dàng hiểu và duy trì mã nguồn.
object ForLoop {
  def main(args: Array[String]): Unit = {
    for (i <- 1 to 5) {
      println(s"For Loop: $i")
    }
    for ( i <- 2 to 10 by 2) {
      println(s"For Loop with step, nhay 2 step: $i")
    }

    println("*************************************************************")
    for (i <- 1 to 5; j <- 1 to 3) {
      println(s"lop kieu for i nam ngoai for j, for j chay truoc: i = $i, j = $j")
    }

    for (i <- 1 until 3) {
      println(s"be hon : $i")
    }

    List(1, 2, 3, 4, 5).foreach { i =>
      println(s"Using foreach: $i")
    }

    val list = List(1, 2, 3, 4, 5)
    for (i <- list) {
      println(s"Using for loop on list: $i")
    }

    println("Yeild*************************************************************")
    val doubledList = for (i <- list) yield i * 2
    println(s"Doubled List: $doubledList")

    val re = for {i <- 1 to 5; if i < 3} yield {
      i * i
    }
    println(s"Filtered and squared values: $re")
  }
}
