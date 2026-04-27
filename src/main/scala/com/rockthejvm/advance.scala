package com.rockthejvm

import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global

object advance extends App{

  //Lazy evaluation

  lazy val a= 2
  lazy val b={
    println("this is also a lazy value")
    43
  }
  val c=b+1

  //a value that is evaluated only when it is first accessed
  //useful in infinite collections

  //psuedo-collecction: Option ,try

  //unsafe code
  def method(): String ="Hello"
  val Op=Option(method())

  //option =collection which contains at most one element:Some value or None

  val stringprocessing=Op match{
    case Some(string)=> s"I have obtained a valid String : $string"
    case None=> "I obtained nothing"
  }
 // try = collection that guards us against exception.It will give us a vakue if code is working ekse it gives us exception

  def methodthrowsexception():String = throw new RuntimeException
  try{
    methodthrowsexception()
  }catch{
    case e:Exception =>"Defend against exception"
  }

  //another way of writing it:
  /*
  val aTry=Try(methodthrowsexception())
  val stringprocessing=aTry match{
  case Success(validValue0 => s" I have obtained a valid string : $validValue"
  case Failure(ex) => s"I have obtained an exception: $ex"
  }
   */

  //Asynchronous programming
  val F=Future //a placeholder object for a value that may not yet exist,
    ({
    println("loading")
    Thread.sleep(1000)
    println("I have completed a value")
    67
  })
    // future works with map,flatmap,filter

  /*
  implicit basic
   */

  //implicit arguments
  def amethod(implicit arg: Int)=arg +1
  implicit val myimplicitvalue:Int=46
  println(amethod)

  //implicoot converstion
  implicit class Myrichinteger(n:Int) {
    def isEven()=n%2==0
  }
  println(23.isEven())
}
