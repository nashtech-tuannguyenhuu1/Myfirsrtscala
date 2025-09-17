package org.nashtech.tuan

// Callbackscala trong Scala là một khái niệm cho phép bạn truyền một hàm (hoặc một đối tượng có thể gọi) vào một hàm khác như một tham số.
// Điều này cho phép bạn định nghĩa hành vi của hàm được gọi sau khi một sự kiện xảy ra hoặc sau khi một tác vụ hoàn thành.
// Callbackscala thường được sử dụng trong các tình huống bất đồng bộ, nơi bạn muốn thực hiện một hành động sau khi một tác vụ
// hoàn thành mà không cần chờ đợi kết quả ngay lập tức.
object Callbackscala {

  def main(args: Array[String]): Unit = {
    // Ví dụ về callback trong Scala
    val numbers = List(1, 2, 3, 4, 5)

    // Hàm xử lý callback
    def processNumbers(numbers: List[Int])(callback: (Int, Int) => Unit): Unit = {
      for (number <- numbers) {
        callback(number, number+1)
      }
    }

    // Callback function để in số
    val printNumber: (Int, Int) => Unit = (num: Int, num2: Int) => println(s"Number: $num $num2")

    // Gọi hàm với callback
    processNumbers(numbers) {
      (num, num2) =>
      println(s"Processing number: $num and $num2")
    }
  }
}
