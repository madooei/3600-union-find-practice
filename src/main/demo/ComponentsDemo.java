package demo;

import practice.Components;

/** A demo of Components on the three examples from the problem. */
public final class ComponentsDemo {

  private ComponentsDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    // Expect 3: {0, 1, 2}, {3, 4}, and {5, 6}.
    int[][] first = {{0, 1}, {1, 2}, {3, 4}, {5, 6}};
    System.out.println("seven vertices, four edges: " + Components.countComponents(7, first));

    // Expect 5: every vertex is a component by itself.
    int[][] second = {};
    System.out.println("five vertices, no edges: " + Components.countComponents(5, second));

    // Expect 2: {0, 1, 2} and {3}. The edge 0 - 2 does not change the count.
    int[][] third = {{0, 1}, {1, 2}, {0, 2}};
    System.out.println("a triangle and a lone vertex: " + Components.countComponents(4, third));
  }
}
