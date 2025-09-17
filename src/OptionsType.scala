package org.nashtech.tuan

// Options trong Scala là một kiểu dữ liệu đại diện cho một giá trị có thể tồn tại hoặc không tồn tại.
// Chúng được sử dụng để xử lý các trường hợp có thể xảy ra giá trị null, giúp tránh lỗi NullPointerException.
// Options có hai trường hợp: Some(value) đại diện cho giá trị tồn tại và None đại diện cho giá trị không tồn tại.
object OptionsType {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một Option với giá trị
    val someValue: Option[Int] = Some(42)
    println(s"Some value: $someValue") // Output: Some value: Some(42)

    // Khởi tạo một Option không có giá trị
    val noValue: Option[Int] = None
    println(s"No value: $noValue") // Output: No value: None

    // Kiểm tra xem Option có giá trị hay không
    if (someValue.isDefined) {
      println(s"Value exists: ${someValue.get}") // Output: Value exists: 42
    } else {
      println("No value exists")
    }

    // Sử dụng getOrElse để cung cấp giá trị mặc định nếu Option là None
    val defaultValue = noValue.getOrElse(0)
    println(s"Default value: $defaultValue") // Output: Default value: 0

    // Sử dụng map để áp dụng hàm lên giá trị trong Option
    val mappedValue = someValue.map(_ * 2)
    println(s"Mapped value: $mappedValue") // Output: Mapped value: Some(84)

    // Sử dụng flatMap để áp dụng hàm trả về Option
    val flatMappedValue = someValue.flatMap(x => Some(x + 10))
    println(s"FlatMapped value: $flatMappedValue") // Output: FlatMapped value: Some(52)

    val list = List(1, 2, 3, 4, 5)
    val optionFromList = list.find(_ > 6).getOrElse("3232")
    println(s"Option from list: $optionFromList") // Output: Option from list: 4
  }
}
