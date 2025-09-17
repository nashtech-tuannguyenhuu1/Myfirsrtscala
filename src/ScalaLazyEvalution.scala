package org.nashtech.tuan

// Lazy evaluation trong Scala là một kỹ thuật cho phép hoãn việc đánh giá biểu thức cho đến khi nó thực sự cần thiết.
// Điều này có thể giúp cải thiện hiệu suất và tiết kiệm tài nguyên, đặc biệt
// khi làm việc với các biểu thức phức tạp hoặc các giá trị có thể không bao giờ được sử dụng.
// Scala cung cấp từ khóa `lazy` để đánh dấu một biến hoặc biểu thức là lười biếng.
// Khi một biến được khai báo là `lazy`, nó sẽ không được đánh giá ngay lập tức khi
// nó được khởi tạo, mà chỉ được đánh giá khi nó được truy cập lần đầu tiên.
object ScalaLazyEvalution {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một biến lười biếng
    lazy val lazyValue: Int = {
      println("Evaluating lazyValue...")
      42
    }
    println("Evaluating pending...")
    // Truy cập lazyValue lần đầu tiên, sẽ kích hoạt việc đánh giá
    println(s"Lazy value: $lazyValue") // Output: Evaluating lazyValue... Lazy value: 42

    // Truy cập lại lazyValue, sẽ không kích hoạt việc đánh giá lại
    println(s"Lazy value again: $lazyValue") // Output: Lazy value again: 42
  }
}
