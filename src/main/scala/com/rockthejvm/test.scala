package com.rockthejvm

object test extends App {

  val number:Int =42

  val bool=false

  val interpol=s"the number is $number "

  val ifExpression = if (number>43) 45 else 999
  val chainedifExpression = {
    if (number>4)println(5)
    else if (number<4) println(-3)
    else println(0)
  }

  val codeblock={
    val a=4

    val c=a + number
    println(c)
  }
}
