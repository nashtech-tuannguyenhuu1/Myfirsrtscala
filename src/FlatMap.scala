package org.nashtech.tuan

// FlatMap trong Scala là một phương thức được sử dụng để kết hợp hai bước: ánh xạ (map) và làm phẳng (flatten).
// Nó cho phép bạn áp dụng một hàm lên từng phần tử của một collection và sau đó kết hợp kết quả thành một collection duy nhất.
// FlatMap thường được sử dụng khi hàm trả về một collection (ví dụ: List, Option) cho mỗi phần tử ban đầu.
// Điều này giúp xử lý các trường hợp mà mỗi phần tử có thể ánh xạ đến nhiều giá trị hoặc không có giá trị nào.
// FlatMap giúp loại bỏ các collection lồng nhau và tạo ra một collection phẳng hơn.
// Ví dụ, nếu bạn có một danh sách các danh sách và muốn kết hợp chúng thành một danh sách duy nhất, bạn có thể sử dụng flatMap để làm điều đó.
// FlatMap cũng có thể được sử dụng với các loại dữ liệu khác như Option, Future, hoặc các cấu trúc dữ liệu khác trong Scala.
// Nó là một công cụ mạnh mẽ cho việc xử lý dữ liệu và làm việc với các collection phức tạp trong Scala.

object FlatMap {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một danh sách các danh sách
    val listOfLists = List(List(List(1, 2), List(3, 4)), List(3, 4), List(5))

    // Sử dụng flatMap để kết hợp các phần tử thành một danh sách duy nhất
    val flattenedList = listOfLists.flatten
    println(s"Flattened List: $flattenedList") // Output: Flattened List: List(1, 2, 3, 4, 5)

    // Sử dụng flatMap với một hàm trả về danh sách
    val numbers = List(1, 2, 3)
    val result = numbers.flatMap(n => List(n, n * 2))
    println(s"Result with flatMap: $result") // Output: Result with flatMap: List(1, 2, 2, 4, 3, 6)
  }
}
