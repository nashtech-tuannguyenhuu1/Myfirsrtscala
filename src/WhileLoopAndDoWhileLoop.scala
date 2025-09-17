package org.nashtech.tuan

object WhileLoopAndDoWhileLoop {

  def main(args: Array[String]): Unit = {
    println("While Loop and Do-While Loop Example-----------------------------------------------------------------")
    whileLoopExample()
    println("-----------------------------------------------------------------")
  }

  def whileLoopExample(): Unit = {
    var i = 0
    while (i < 5) {
      println(s"While Loop: $i")
      i += 1
    }

    val numbers = List(1, 2, 3, 4, 5)
    var index = 0
    do {
      println(s"Do-While Loop: ${numbers(index)}")
      index += 1
    } while (index < numbers.length)
  }
}
