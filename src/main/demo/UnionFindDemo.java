package demo;

import practice.UnionFind;

/** A demo of UnionFind on the unions Kruskal's algorithm makes on its example graph. */
public final class UnionFindDemo {

  private UnionFindDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    UnionFind sets = new UnionFind(6);

    // Expect 6: every element starts in a set by itself.
    System.out.println("count: " + sets.count());

    // The unions for the first four edges Kruskal's algorithm takes.
    sets.union(0, 2);
    sets.union(1, 3);
    sets.union(4, 5);
    sets.union(1, 4);

    // Expect 2: the sets are {0, 2} and {1, 3, 4, 5}.
    System.out.println("count: " + sets.count());

    // Expect true, then false.
    System.out.println("connected(3, 5): " + sets.connected(3, 5));
    System.out.println("connected(2, 3): " + sets.connected(2, 3));

    // Expect 1, and 1 for every element: 1 is the root of the larger tree.
    sets.union(2, 3);
    System.out.println("count: " + sets.count());
    for (int x = 0; x <= 5; x++) {
      System.out.println("find(" + x + "): " + sets.find(x));
    }
  }
}
