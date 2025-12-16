package models.locationlists

import models.{Coordinates, Location}

import scala.concurrent.Future

abstract case class LocationList(locations: List[Coordinates]) {

  /*
  Resolves the list into a matrix of times to travel between each and every Location
  In this case it's going to be hitting the API to grab this matrix, which is why it's async
  Would be nice to have a synchronous version as well, but for now this project is strictly meant to work with an api
   */
  def fetchDistanceMatrix: Future[Array[Array[Double]]]

}
