package org.nashtech.tuan

// no  nhu static rua
// FunctionScala trong Scala la mot kieu ham co the duoc goi
// tu dong ma khong can phai tao ra mot doi tuong cua lop.
object FunctionScala {

  private val a = 5
  private object Math {
    def add(a: Int, b: Int): Int = {
      a + b
    }

    def subtract(a: Int, b: Int): Int = {
      a - b
    }

    def multiply(a: Int, b: Int): Int = a * b

    def divide(a: Int, b: Int): Double = a / b
  }

  def main(args: Array[String]): Unit = {
    println("Function Scala Example:")
    println("Addition: " + Math.add(5, 3) + FunctionScala.a) // Output: 8
    println("Subtraction: " + Math.subtract(5, 3)) // Output: 2
    println("Multiplication: " + Math.multiply(5, 3)) // Output: 15
    try {
      println("Division: " + Math.divide(5, 0)) // Throws ArithmeticException
    } catch {
      case e: ArithmeticException => println(e.getMessage) // Output: Division by zero
    }
  }
}
