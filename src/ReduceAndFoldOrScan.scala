package org.nashtech.tuan

// Reduce trong Scala là một phương thức được sử dụng để kết hợp các phần tử của một collection thành một giá trị duy nhất bằng cách áp dụng một hàm hai tham số.
// Nó thường được sử dụng để tính toán tổng, tích, hoặc các phép toán khác trên
// các phần tử của collection.
// Fold là một phương thức tương tự như reduce, nhưng nó cho phép bạn cung cấp một giá trị khởi tạo (initial value) và có thể xử lý các trường hợp collection rỗng.
// Fold có thể được sử dụng để tính toán các giá trị phức tạp hơn và
// có thể trả về một giá trị khác kiểu với collection ban đầu.
// Scan là một phương thức tương tự như fold, nhưng nó trả về một collection mới chứa tất cả các giá trị trung gian trong quá trình tính toán.
object ReduceAndFoldOrScan {

  def main(args: Array[String]): Unit = {
    // Khởi tạo một danh sách các số nguyên
    val numbers = List(1, 2, 3, 4, 5)

    // Sử dụng reduce để tính tổng các phần tử
    val sum = numbers.reduce((a, b) => a + b)
    println(s"Sum using reduce: $sum") // Output: Sum using reduce: 15

    // Sử dụng fold để tính tổng với giá trị khởi tạo
    val sumWithInitial = numbers.fold(10)((a, b) => a + b)
    println(s"Sum using fold with initial value: $sumWithInitial") // Output: Sum using fold with initial value: 25

    // Sử dụng scan để tính tổng và trả về danh sách các giá trị trung gian
    val scannedValues = numbers.scan(330)((a, b) => a + b)
    println(s"Scanned values: $scannedValues") // Output: Scanned values: List(330, 331, 333, 336, 340, 345)

    println(numbers.reduceLeft((a, b) => a + b)) // Output: 15
    println(numbers.reduceRight((a, b) => a + b)) // Output: 15
    println(numbers.reduceLeft(_ + _)) // Output: 15
    println(numbers.reduceRight(_ + _)) // Output: 15
    println(numbers.foldLeft(10)((a, b) => a + b)) // Output: 25
    println(numbers.foldRight(10)((a, b) => a + b)) // Output: 25
    // Sử dụng reduceLeft để tính tổng từ trái sang phải
    val sumLeft = numbers.reduceLeft((a, b) => a + b)
    println(s"Sum using reduceLeft: $sumLeft") // Output: Sum using reduceLeft: 15
    // Sử dụng reduceRight để tính tổng từ phải sang trái
    val sumRight = numbers.reduceRight((a, b) => a + b)
    println(s"Sum using reduceRight: $sumRight") // Output: Sum using reduce
    println(numbers.scanLeft(330)((a, b) => a + b)) // Output: List(330, 331, 333, 336, 340, 345)
    val numbers2 = List(1, 2, 3, 0, 5)
    println(numbers2.scanRight(330)((a, b) => a + b)) // Output: List(341, 340, 338, 335, 335, 330)
    val numbers4 = List(1, 2, 3, 0, 5)
    println(numbers4.foldRight(330)((a, b) => a + b)) // Output: 341
    println(numbers4.foldLeft(330)((a, b) => a + b)) // Output: 341
  }
}
