package com.rockthejvm

object object1 extends App {

  class father {
    val age: Int=0

    def eat() = println("Im eating")
  }
  val father1=new father

  class child(val name: String) extends father {
    val aDog = new child("lucky")

    //polymorhism
    val a: child =new child(("doggy"))
    a.eat()
  }
  abstract class b{
    protected val g=true
    def walk(): Unit
  }
  trait  carnivore {
    def eat(animal:father):Unit
  }
}
