package com.rockthejvm

object functionprogramming extends App {

  class Person(name: String) {
    def apply(age: Int) = print(s"This is my age = $age ")
  }

  val a = new Person("Harsh")
  a.apply(18)
  a(18) //Invoking as a function

  /*
  Scala as Function programming:
  we can create functions
  pass functions as arguments
  return functions as results
  */

  //creating a function
  val func = new Function1[Int, Int] {
    override def apply(arg: Int): Int = arg + 1
  }
  func(10)

  //another function with 2 arguments
  val func1 = new Function2[String, String, String] {
    override def apply(v1: String, v2: String): String = v1 + v2
  }
  func1("Hello", "World")

  //sugar syntax
  /*
  =>They make the complex boiler plate functions to small simple versions
   */

  val b: Int => Int = (x: Int) => 2 * x
  a(4)

  /*
  The above code is just another way of writing:

  val b:Function3[Int,Int]=new Function3[Int,Int]{
  override def apply(x: Int)=2*x
  }
   */

  /*High order function=> take functions as result or as arguments otr both
   */
  val mappedlist: List[Int] = List(1, 2, 3).map(x => x + 1) //Higher order function
  println(mappedlist)

  val flatmappedlist = List(1, 2, 3).flatMap((x => List(x, 3 * x))) //flatmap concatenates small list to big list
  println(flatmappedlist) //output (1,3,2,6,3,9}
  /*
  alterantive syntax
  val aFlatMappedlist =List(1,2,3).flatMap{x=>List(x,2*x)
   */


  //filter
  /*
  return values that are true
  values for which the predicate is true
  int=>boolean
   */
   val filterList=List(1,2,3,4,5).filter(_<=3) //equivalent to x => x <=3

    //FLatMap example with all pairs between the numbers 1,2,3 and the ketters 'a','b','c'
    val allpairs=List(1,2,3).flatMap(number => List('a','b','c').map(letter=>s"$number-$letter"))

    //for comprehension

    val f=for{
      number <- List(1,2,3)
      letter<- List('a','b','c')
    } yield s"$number-$letter"
}

/*
collections
 */

//list

val list=List(1,2,3,4,5)
val firstelemnet=list.head
val lastrest=list.tail

val prependedlist=0::list // list(0,1,2,3,4,5)
val extendelist=0+:list :+6 //list(0,1,2,3,4,5,6)

//sequences

val seq:Seq[Int]=Seq(1,2,3)
val d=seq(1)

//vectors (fast in nature and same method as list or sequence)
val vec=Vector(1,2,3,4,5)

//sets= does not allow duplicates

val aSet =Set(1,2,3,4,1,2,3) //set(1,2,3,4)

/*
check if a set has a number or not
 */

val set=aSet.contains(5) //false
val set2=aSet+5 //add 5 in set
val set3=aSet-5 // removes 5

//ranges

val ran=1 to 1000
val twoByTwo= ran.map(x=>2*x).toList // convert to list (2,4,6....2000)


//tuples = group of values (similar in python)

val tup=("a","b",2)

//maps
val aphonebook:Map[String,Int]=Map(
  ("Daniel",323213),
  ("Jane"->31313)
)