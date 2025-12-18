object SimulatedAnnealing {
  // Energy at s (e.g. the function we are trying to minimize, as in it calculates travel time for a solution)
  private def Es(path: Array[Int]): Unit = {
    path.sliding(2).map { case Array(a,b) => dist(a,b) }
  }

  // Temp function, decreases temp to 0 in a linear fashion
  private def T(k: Int, kmax: Int, kT: Int): Double = {
    (1 - k.toDouble / kmax) * kT
  }

  private def dE(s: Array[Int], u: Int, v: Int): Double = {
    val su = s(u)
    val sv = s(v)

    // Old distances
    val a = dist(s(u - 1), su)
    val b = dist(s(u + 1), su)
    val c = dist(s(v - 1), sv)
    val d = dist(s(v + 1), sv)

    // New distances
    val na = dist(s(u - 1), sv)
    val nb = dist(s(u + 1), sv)
    val nc = dist(s(v - 1), su)
    val nd = dist(s(v + 1), su)

    if (v == u + 1) {
      (na + nd) - (a + d)
    } else if (u == v + 1) {
      (nc + nb) - (c + b)
    } else {
      (na + nb + nc + nd) - (a + b + c + d)
    }
  }
}
