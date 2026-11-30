package practice;

/** Practice problem: union-find on numbered elements, with arrays. */
public class UnionFind {
  private int[] parent;  // element -> its parent; a root is its own parent
  private int[] size;    // root -> how many elements its tree holds
  private int count;     // how many disjoint sets there are

  // Creates the elements 0 through numElements - 1, each in a set by itself.
  // Assumes numElements is positive.
  public UnionFind(int numElements) {
    parent = new int[numElements];
    size = new int[numElements];
    for (int x = 0; x < numElements; x++) {
      parent[x] = x;
      size[x] = 1;
    }
    count = numElements;
  }

  // Returns the root of the tree that contains x, and points every element
  // on the path from x straight at the root.
  // Assumes x is one of the elements.
  public int find(int x) {
    if (parent[x] == x) {
      return x;
    }
    int root = find(parent[x]);
    parent[x] = root;  // on the way back, point x straight at the root
    return root;
  }

  // Merges the set that contains x with the set that contains y.
  // Assumes x and y are both elements.
  public void union(int x, int y) {
    int rootX = find(x);
    int rootY = find(y);
    if (rootX == rootY) {
      return;  // already in the same set
    }
    // union by size: rootY becomes the root of the smaller tree
    if (size[rootX] < size[rootY]) {
      int temp = rootX;
      rootX = rootY;
      rootY = temp;
    }
    parent[rootY] = rootX;
    size[rootX] = size[rootX] + size[rootY];
    count--;
  }

  // Returns true if x and y are in the same set.
  // Assumes x and y are both elements.
  public boolean connected(int x, int y) {
    return find(x) == find(y);
  }

  // Returns the number of disjoint sets.
  public int count() {
    return count;
  }
}
