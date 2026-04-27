package com.rockthejvm

object contextabstractions {

  //context parameters/argumemts
       val alist=List(1,5,3,2)
       val order=alist.sorted //contextual argument :(descendingordering)

       //here we are defining to order the list descding way through givem
       given descendingorder: Ordering[Int]=Ordering.fromLessThan(_ >_)

       trait Combinator[A] {
         def combine(x: A,y:A):A

       }
       def combineAll[A](list: List[A])(using combinator: Combinator[A]):A =
         list.reduce((a,b)=>combinator.combine(a,b))

       given intCombinator: Combinator[Int]=new Combinator[Int] {
         override def combine(x:Int,y:Int)=x+y
       }

        val sum = combineAll(alist)

  //context args are useful for type classes , depemdemcy injection and type level programming

  //extension methods

        case class person(name:String) {
        def greet(): String = s"hi my name us $name"
       }
                  extension (string:String)
                  def greet(): String=new person(string).greet()
        val greeting="harsh".greet() //"type enrichmemt (enhance existing classes to suit our needs)

       //POWER
        extension  [A] (list:List[A])
          def combineAllValues(using combinator: Combinator[A]):A=
             list.reduce(combinator.combine)
        def main(args:Array[String]):Unit = {
          println(order)
          println(sum)
  }
}
