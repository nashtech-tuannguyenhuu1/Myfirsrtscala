package org.nashtech.tuan

// List trong scala là một cấu trúc dữ liệu immutable, có thể chứa các phần tử cùng kiểu hoặc khác kiểu.
// Các thao tác trên list bao gồm: nối, ánh xạ, lọc, giảm, tìm kiếm và kiểm tra sự tồn tại của phần tử.
// List là một trong những cấu trúc dữ liệu cơ bản trong Scala, được sử dụng rộng rãi trong lập trình hàm.
// Các thao tác trên list thường được thực hiện bằng các hàm cao cấp như map, filter, reduce, find và contains.
object ListScala {

  def main(args: Array[String]): Unit = {
    val list1 = List(1, 2, 3, 4, 5)
    val list2 = List(6, 7, 8, 9, 10)

    // Concatenating two lists
    val concatenatedList = list1 ++ list2
    println(s"Concatenated List: $concatenatedList") // Output: Concatenated List: List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    // Mapping over a list
    val mappedList = list1.map(x => x * 2)
    println(s"Mapped List: $mappedList") // Output: Mapped List: List(2, 4, 6, 8, 10)

    // Filtering a list
    val filteredList = list1.filter(x => x % 2 == 0)
    println(s"Filtered List (even numbers): $filteredList") // Output: Filtered List (even numbers): List(2, 4)

    // Reducing a list
    val reducedValue = list1.reduce((x, y) => x + y)
    println(s"Reduced Value (sum): $reducedValue") // Output: Reduced Value (sum): 15

    // Finding an element in a list
    val foundElement = list1.find(x => x == 3)
    println(s"Found Element: $foundElement") // Output: Found Element: Some(3)

    // Checking if a list contains an element
    val containsElement = list1.contains(3)
    println(s"Contains Element (3): $containsElement") // Output: Contains Element (3): true

    println(1 :: 3 :: 5 :: Nil) // Output: List(1, 3, 5)

    println(0 :: list1) // Output: List(0, 1, 2, 3, 4, 5)
    println(list1 ::: list2) // Output: List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    println(list2.head) // Output: 6
    println(list2.tail) // Output: List(7, 8, 9, 10)
    println(list2.isEmpty) // Output: false
    println(list2.length) // Output: 5
    println(list2.reverse) // Output: List(10, 9, 8, 7, 6)
    println(list2.mkString(", ")) // Output: 6, 7, 8, 9, 10
    println(list2.sorted) // Output: List(6, 7, 8, 9, 10)
    println(list2.map(x => x * 2)) // Output: List(12, 14, 16, 18, 20)
    println(list2.filter(x => x % 2 == 0)) // Output: List(6, 8, 10)
    println(list2.foldLeft(0)((acc, x) => acc + x)) // Output: 40
    println(list2.foldRight(0)((x, acc) => x + acc)) // Output: 40
    println(list2.exists(x => x > 5)) // Output: true
    println(list2.forall(x => x < 15)) // Output: true
    println(list2.zipWithIndex) // Output: List((6,0), (7,1), (8,2), (9,3), (10,4))
    println(list2.groupBy(x => x % 2 == 0)) // Output: List(false -> List(7, 9), true -> List(6, 8, 10))
    println(list2.partition(x => x % 2 == 0)) // Output: (List(6, 8, 10), List(7, 9))
    println(list2.scanLeft(0)(_ + _)) // Output: List(0, 6, 13, 21, 30, 40)
    println(list2.scanRight(0)(_ + _)) // Output: List(40, 34, 27, 19, 10, 0)
    println(list2.take(3)) // Output: List(6, 7, 8)
    println(list2.drop(3)) // Output: List(9, 10)
    println(list2.takeWhile(x => x < 9)) // Output: List(6, 7, 8)
    println(list2.dropWhile(x => x < 9)) // Output: List(9, 10)
    println(list2.span(x => x < 9)) // Output: (List(6, 7, 8), List(9, 10))
    println(list2.slice(1, 4)) // Output: List(7, 8, 9)
    println(list2.init) // Output: List(6, 7, 8, 9)
    println(list2.last) // Output: 10
    println(list2.lastOption) // Output: Some(10)
    println(list2.indexOf(8)) // Output: 2
    println(list2.indexWhere(x => x > 8)) // Output: 3
    println(list2.indexOfSlice(List(8, 9))) // Output: 2
    println(list2.indexOfSlice(List(11, 12))) // Output: -1
    println(list2.containsSlice(List(8, 9))) // Output: true
    println(list2.containsSlice(List(11, 12))) // Output: false
    println(list2.count(x => x > 7)) // Output: 3
    println(list2.distinct) // Output: List(6, 7, 8, 9, 10)
    println(list2.diff(List(8, 9))) // Output: List(6, 7, 10)
    println(list2.intersect(List(8, 9, 11))) // Output: List(8, 9)
    println(list2.union(List(11, 12))) // Output: List(6, 7, 8, 9, 10, 11, 12)
    println(list2.max) // Output: 10
  }
}
