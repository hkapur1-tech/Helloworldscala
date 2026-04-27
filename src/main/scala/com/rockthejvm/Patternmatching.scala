package com.rockthejvm

object Patternmatching extends App{
 // creating a switch case which is similar to python switchcase

  val Integer=34
  val order=Integer match{
    case 1=>"first"
    case 2=>"second"
    case 3=>"third"
    case _=>Integer + "th" //default case
  }

  // println(order)

  // Pattern match is an expression so we can assign it to a value.

  //case class decomposition
   case class Person(name:String,age:Int)
  val a=Person("Bob",43)

  val personGreeting= a match{
    case Person(n,a)=> s"Hi , my name is $n and I am $a years old"
    case _ => "Something else"
  }
  println((personGreeting))
  //tuples

  val tup=("harsh","rock")
  val BandDescription= tup match{
    case(band,genre) => s"$band belongs to the genre $genre"
    case _=> "I dont know the band"
  }

  //list
  val alist =List(1,2,3)
  val listDescription =alist match{
    case List(_,2,_) => "List containg 2 on its second postion" //This will for the list having three elements with 2 in middle , it will ignore everything else
    case _=>"unknown list"
  }

  //Note: If there are no pattern match then it will go to default case tto avoid the MatchError
  //PM try all cases in sequence
}

