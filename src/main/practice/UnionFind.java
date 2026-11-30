package practice;

/** Practice problem: union-find on numbered elements, with arrays. */
public class UnionFind {
  private int[] parent;  // element -> its parent; a root is its own parent
  private int[] size;    // root -> how many elements its tree holds
  private int count;     // how many disjoint sets there are

  // Creates the elements 0 through numElements - 1, each in a set by itself.
  // Assumes numElements is positive.
  public UnionFind(int numElements) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Returns the root of the tree that contains x, and points every element
  // on the path from x straight at the root.
  // Assumes x is one of the elements.
  public int find(int x) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Merges the set that contains x with the set that contains y.
  // Assumes x and y are both elements.
  public void union(int x, int y) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Returns true if x and y are in the same set.
  // Assumes x and y are both elements.
  public boolean connected(int x, int y) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Returns the number of disjoint sets.
  public int count() {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }
}
