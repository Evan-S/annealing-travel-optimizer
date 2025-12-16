package models

sealed trait Location

case class Coordinates(lon: Double, lat: Double) extends Location

case class Address(address: String) extends Location