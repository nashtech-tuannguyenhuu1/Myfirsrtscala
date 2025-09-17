package org.nashtech.tuan

object IfElseStatement {

  private val x =  30
  private val y = 20
  private var res = ""

  def main(args: Array[String]): Unit = {

    if ( x == 30 && y == 20 ) {
      res = "x is 30 and y is 20"
    } else if ( x == 30 && y != 20 ) {
      res = "x is 30 and y is not 20"
    } else if ( x != 30 && y == 20 ) {
      res = "x is not 30 and y is 20"
    } else {
      res = "x is not 30 and y is not 20"
    }

    println(res) // Output: x is 30 and y is 20
    println(if (x != 30) "x !=30" else "x == 30") // Output: x == 30
  }
}
