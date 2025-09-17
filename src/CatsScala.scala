package org.nashtech.tuan

// cats là một thư viện trong Scala cung cấp các công cụ và cấu trúc dữ liệu để làm việc với lập trình hàm.
// Nó cung cấp các khái niệm như Functor, Monad, Applicative, và
// các cấu trúc dữ liệu như Option, Either, và Validated để xử lý các
// tình huống bất thường và làm việc với các giá trị có thể không tồn tại.
// Cats giúp cải thiện khả năng tái sử dụng mã nguồn và làm cho mã trở nên

object CatsScala {

  def main(args: Array[String]): Unit = {
    // Ví dụ sử dụng Cats để làm việc với Option
    //import cats.implicits._

    val option1: Option[Int] = Some(42)
    val option2: Option[Int] = None

    // Sử dụng Functor để áp dụng hàm vào giá trị trong Option
    val incrementedOption1 = option1.map(_ + 1) // Some(43)
    val incrementedOption2 = option2.map(_ + 1) // None

    println(s"Incremented Option 1: $incrementedOption1") // Output: Incremented Option 1: Some(43)
    println(s"Incremented Option 2: $incrementedOption2") // Output: Incremented Option 2: None

    // Sử dụng Monad để kết hợp các Option
    val combinedOption = for {
      a <- option1
      b <- option2
    } yield a + b

    println(s"Combined Option: $combinedOption") // Output: Combined Option: None
  }
}
