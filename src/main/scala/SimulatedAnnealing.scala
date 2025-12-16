object SimulatedAnnealing {
  // Energy at s (e.g. the function we are trying to minimize, as in it calculates travel time for a solution)
  private def es(path: Array[]): Unit = {
    path.sliding(2).map { case Array(a,b) => dist(a,b) }
  }

}
