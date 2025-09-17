package org.nashtech.tuan

// Set trong scala la mot tap hop cac phan tu khong trung lap
// Set la mot kieu du lieu khong co thu tu, khong cho phep
// cac phan tu trung lap va cung cap mot so phuong thuc de thuc
// hien cac phep toan tap hop nhu hop, giao, hieu.
object SetsScala {

  def main(args: Array[String]): Unit = {
    println("Sets Example-----------------------------------------------------------------")

    // Create a set
    val set1 = Set(1, 2, 3, 4, 5)
    println(s"Set1: $set1") // Output: Set1: Set(1, 2, 3, 4, 5)

    // Add an element to the set
    val set2 = set1 + 6
    println(s"Set2 after adding 6: $set2") // Output: Set2 after adding 6: Set(1, 2, 3, 4, 5, 6)

    // Remove an element from the set
    val set3 = set2 - 3
    println(s"Set3 after removing 3: $set3") // Output: Set3 after removing 3: Set(1, 2, 4, 5, 6)

    // Check if an element exists in the set
    println(s"Does Set3 contain 4? ${set3.contains(4)}") // Output: Does Set3 contain 4? true

    // Union of two sets
    val set4 = Set(5, 6, 7)
    val unionSet = set3 union set4
    println(s"Union of Set3 and Set4: $unionSet") // Output: Union of Set3 and Set4: Set(1, 2, 4, 5, 6, 7)

    // Intersection of two sets
    val intersectionSet = set3 intersect set4
    println(s"Intersection of Set3 and Set4: $intersectionSet") // Output: Intersection of Set3 and Set4: Set(5)

    // Difference of two sets
    val differenceSet = set3 diff set4
    println(s"Difference of Set3 and Set4: $differenceSet") // Output: Difference of Set3 and Set4: Set(1, 2, 4)

    println(set2.++(set4)) // Output: Set(1, 2, 3, 4, 5, 6, 7)
    println(set2.&(set4)) // Output: Set(5, 6)
    println("-----------------------------------------------------------------")
  }
}
