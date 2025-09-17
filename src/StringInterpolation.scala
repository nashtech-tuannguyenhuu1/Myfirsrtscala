package org.nashtech.tuan

// StringInterpolation trong Scala cho phép bạn chèn các biến và biểu thức vào trong chuỗi một cách dễ dàng và trực quan.
// Nó cung cấp các phương thức khác nhau để định dạng chuỗi, bao gồm:
// - Chuỗi thường: Sử dụng dấu `$` để chèn biến.
// - Chuỗi định dạng: Sử dụng `f` để định dạng chuỗi với
//   các kiểu dữ liệu cụ thể.
// - Chuỗi thô: Sử dụng `raw` để hiển thị chuỗi
//   mà không cần xử lý các ký tự đặc biệt như `\n`.
// - Chuỗi đa dòng: Sử dụng `s` để chèn biến và biểu thức vào trong chuỗi.
// String interpolation giúp làm cho mã nguồn trở nên ngắn gọn và dễ đọc hơn, đồng thời hỗ trợ định dạng chuỗi một cách linh hoạt.
object StringInterpolation {
  private val name = "Tuan" : String
  private val age = 30 : Int

  def main(args: Array[String]): Unit = {
    println(name + " is" + age + " years old.")
    println(s"$name is $age yeas old.")
    println(f"$name%s is $age%d years old.")
    println(raw"$name is $age years old.")
    println(s"Hello, $name! You are ${age + 1} years old next year.")
    println(s"Hello \nworld")
    println(raw"Hello \nworld")
  }
}
