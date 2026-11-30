package practice;

/** Practice problem: counting the connected components of a graph with union-find. */
public final class Components {

  private Components() {
    // This class should not be instantiated!
  }

  // Returns the number of connected components of the undirected graph with
  // the vertices 0 through numVertices - 1 and the given edges. Each edge is
  // an array of its two endpoints. Assumes numVertices is positive and every
  // endpoint is between 0 and numVertices - 1.
  public static int countComponents(int numVertices, int[][] edges) {
    UnionFind sets = new UnionFind(numVertices);
    for (int[] edge : edges) {
      sets.union(edge[0], edge[1]);
    }
    return sets.count();
  }
}
