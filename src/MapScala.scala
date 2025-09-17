package org.nashtech.tuan

// maps trong scala laf key value pairs, tương tự như dictionary trong Python hoặc hash map trong Java.
// Chúng cho phép lưu trữ và truy cập dữ liệu theo cặp khóa-giá trị, giúp tra cứu nhanh chóng và hiệu quả.
// Các thao tác trên maps bao gồm: thêm, xóa, cập nhật, tra cứu và lọc các phần tử.
object MapScala {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một map với các cặp khóa-giá trị
    val map1 = Map("a" -> 1, "b" -> 2, "c" -> 3)
    println(s"Map 1: $map1") // Output: Map 1: Map(a -> 1, b -> 2, c -> 3)

    // Thêm một cặp khóa-giá trị mới vào map
    val map2 = map1 + ("d" -> 4)
    println(s"Map 2: $map2") // Output: Map 2: Map(a -> 1, b -> 2, c -> 3, d -> 4)

    // Cập nhật giá trị của một khóa
    val map3 = map2 + ("b" -> 5)
    println(s"Map 3: $map3") // Output: Map 3: Map(a -> 1, b -> 5, c -> 3, d -> 4)

    // Xóa một cặp khóa-giá trị
    val map4 = map3 - "c"
    println(s"Map 4: $map4") // Output: Map 4: Map(a -> 1, b -> 5, d -> 4)

    // Tra cứu giá trị theo khóa
    val valueB = map4.get("b")
    println(s"Value of key 'b': $valueB") // Output: Value of key 'b': Some(5)

    // Lọc các phần tử trong map
    val filteredMap = map4.filter { case (key, value) => value > 2 }
    println(s"Filtered Map (value > 2): $filteredMap") // Output: Filtered Map (value > 2): Map(b -> 5, d -> 4)

    // Duyệt qua các phần tử trong map
    for ((key, value) <- map4) {
      println(s"Key: $key, Value: $value")
    }

    // Chuyển đổi map thành danh sách các cặp khóa-giá trị
    val listFromMap = map4.toList
    println(s"List from Map: $listFromMap") // Output: List from Map: List((a,1), (b

    val bd = map4.toList.flatMap({
      case (key, value) => List(s"Key: $key", s"Value: $value")
    })
    println(s"FlatMap from Map: $bd") // Output: FlatMap from Map: List(Key: a, Value: 1, Key: b, Value: 5, Key: d, Value: 4)
  }
}
