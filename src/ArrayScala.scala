package org.nashtech.tuan

// Array la co dinh va co the thay doi gia tri cua cac phan tu
// Array trong Scala la mot kieu du lieu co dinh, co the chua nhieu phan tu cung kieu du lieu
object ArrayScala {

  def main(args: Array[String]): Unit = {
    // Declare and initialize an array
    val numbers: Array[Int] = Array(1, 2, 3, 4, 5)

    // Access elements in the array
    println(s"First element: ${numbers(0)}") // Output: First element: 1

    // Modify an element in the array
    numbers(0) = 10
    println(s"Modified first element: ${numbers(0)}") // Output: Modified first element: 10

    // Iterate through the array using a for loop
    println("Array elements:")
    for (num <- numbers) {
      println(num)
    }

    for (i <- 0 to (numbers.length - 1)) {
      println(s"Element at index $i: ${numbers(i)}")
    }

    // Use map to create a new array with each element doubled
    val doubledNumbers = numbers.map(_ * 2)
    println(s"Doubled numbers: ${doubledNumbers.mkString(", ")}") // Output: Doubled numbers: 20, 2, 6, 8, 10
  }
}
