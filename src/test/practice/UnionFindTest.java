package practice;

import java.lang.reflect.Field;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests for union-find on the elements 0 to n - 1, with arrays. */
public class UnionFindTest {

  @Test
  public void newUnionFindCountsEveryElementAsASet() {
    UnionFind sets = new UnionFind(5);
    assertEquals(5, sets.count());
  }

  @Test
  public void findOfNewElementReturnsItself() {
    UnionFind sets = new UnionFind(5);
    assertEquals(3, sets.find(3));
  }

  @Test
  public void newElementIsConnectedToItself() {
    UnionFind sets = new UnionFind(5);
    assertTrue(sets.connected(3, 3));
  }

  @Test
  public void twoNewElementsAreNotConnected() {
    UnionFind sets = new UnionFind(5);
    assertFalse(sets.connected(0, 1));
  }

  @Test
  public void unionConnectsTwoElements() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    assertTrue(sets.connected(0, 1));
  }

  @Test
  public void unionConnectsInBothOrders() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    assertTrue(sets.connected(1, 0));
  }

  @Test
  public void unionGivesBothElementsTheSameRoot() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    assertEquals(sets.find(0), sets.find(1));
  }

  @Test
  public void unionLeavesOtherElementsApart() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    assertFalse(sets.connected(0, 2));
  }

  @Test
  public void unionOfTwoSetsLowersTheCount() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    assertEquals(4, sets.count());
  }

  @Test
  public void unionOfElementsAlreadyTogetherKeepsTheCount() {
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    sets.union(1, 0);
    assertEquals(4, sets.count());
  }

  @Test
  public void unionOfAnElementWithItselfKeepsTheCount() {
    UnionFind sets = new UnionFind(5);
    sets.union(2, 2);
    assertEquals(5, sets.count());
  }

  @Test
  public void connectionCarriesAcrossTwoUnions() {
    // 0 and 2 were never merged directly, but both were merged with 1.
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    sets.union(1, 2);
    assertTrue(sets.connected(0, 2));
  }

  @Test
  public void unionMergesWholeSets() {
    // {0, 1} and {2, 3} merge through 1 and 2, so 0 and 3 end up together.
    UnionFind sets = new UnionFind(5);
    sets.union(0, 1);
    sets.union(2, 3);
    sets.union(1, 2);
    assertTrue(sets.connected(0, 3));
  }

  @Test
  public void unionOfTreesOfTheSameSizePutsTheSecondRootUnderTheFirst() {
    UnionFind sets = new UnionFind(2);
    sets.union(0, 1);
    assertEquals(0, parent(sets)[1]);
  }

  @Test
  public void unionPutsTheSmallerTreeUnderTheLargerOne() {
    // The tree of 0 has two elements, and the tree of 2 has one. So 2 goes
    // under 0, even though 2 is the first argument.
    UnionFind sets = new UnionFind(3);
    sets.union(0, 1);
    sets.union(2, 0);
    assertEquals(0, parent(sets)[2]);
  }

  @Test
  public void kruskalUnionsLeaveTwoSets() {
    UnionFind sets = kruskalUnions();
    assertEquals(2, sets.count());
  }

  @Test
  public void kruskalUnionsConnectThreeAndFive() {
    UnionFind sets = kruskalUnions();
    assertTrue(sets.connected(3, 5));
  }

  @Test
  public void kruskalUnionsLeaveTwoAndThreeApart() {
    UnionFind sets = kruskalUnions();
    assertFalse(sets.connected(2, 3));
  }

  @Test
  public void lastKruskalUnionLeavesOneSet() {
    UnionFind sets = kruskalUnions();
    sets.union(2, 3);
    assertEquals(1, sets.count());
  }

  @Test
  public void lastKruskalUnionPutsTheSmallerTreeUnderTheLargerOne() {
    // Before union(2, 3), the tree of 0 has two elements and the tree of 1 has
    // four. So 0 goes under 1.
    UnionFind sets = kruskalUnions();
    sets.union(2, 3);
    assertEquals(1, parent(sets)[0]);
  }

  @Test
  public void lastKruskalUnionAddsTheSizesAtTheRoot() {
    UnionFind sets = kruskalUnions();
    sets.union(2, 3);
    assertEquals(6, size(sets)[1]);
  }

  @Test
  public void findOnALongPathReturnsTheRoot() {
    UnionFind sets = heightThreeTree();
    assertEquals(0, sets.find(7));
  }

  @Test
  public void findPointsTheStartOfThePathAtTheRoot() {
    UnionFind sets = heightThreeTree();
    sets.find(7);
    assertEquals(0, parent(sets)[7]);
  }

  @Test
  public void findPointsTheMiddleOfThePathAtTheRoot() {
    UnionFind sets = heightThreeTree();
    sets.find(7);
    assertEquals(0, parent(sets)[6]);
  }

  @Test
  public void findLeavesElementsOffThePathAlone() {
    UnionFind sets = heightThreeTree();
    sets.find(7);
    assertEquals(2, parent(sets)[3]);
  }

  @Test
  public void chainOfUnionsConnectsTheEnds() {
    UnionFind sets = chain(1000);
    assertTrue(sets.connected(0, 999));
  }

  @Test
  public void chainOfUnionsLeavesOneSet() {
    UnionFind sets = chain(1000);
    assertEquals(1, sets.count());
  }

  @Test
  public void evenAndOddElementsMakeTwoSets() {
    UnionFind sets = new UnionFind(1000);
    for (int x = 2; x < 1000; x++) {
      sets.union(x, x - 2);
    }
    assertEquals(2, sets.count());
  }

  @Test
  public void chainOfUnionsOnManyElementsKeepsTheRecursionShort() {
    // Without union by size, these unions make a chain of 100000 elements, and
    // the recursion in find runs out of stack.
    UnionFind sets = chain(100000);
    assertTrue(sets.connected(0, 99999));
  }

  // Six elements, with the unions for the first four edges Kruskal's
  // algorithm takes on the graph from the chapter on minimum spanning trees.
  // That leaves the sets {0, 2} and {1, 3, 4, 5}.
  private UnionFind kruskalUnions() {
    UnionFind sets = new UnionFind(6);
    sets.union(0, 2);
    sets.union(1, 3);
    sets.union(4, 5);
    sets.union(1, 4);
    return sets;
  }

  // Eight elements in one tree of height 3, with the path 7 -> 6 -> 4 -> 0.
  // Every union is between two trees of the same size.
  private UnionFind heightThreeTree() {
    UnionFind sets = new UnionFind(8);
    sets.union(0, 1);
    sets.union(2, 3);
    sets.union(4, 5);
    sets.union(6, 7);
    sets.union(4, 6);
    sets.union(0, 2);
    sets.union(0, 4);
    return sets;
  }

  // The elements 0 to numElements - 1, merged by union(1, 0), union(2, 1),
  // and so on.
  private UnionFind chain(int numElements) {
    UnionFind sets = new UnionFind(numElements);
    for (int x = 1; x < numElements; x++) {
      sets.union(x, x - 1);
    }
    return sets;
  }

  private int[] parent(UnionFind sets) {
    return (int[]) readField(sets, "parent");
  }

  private int[] size(UnionFind sets) {
    return (int[]) readField(sets, "size");
  }

  // Reads a private field of an object by reflection.
  private static Object readField(Object object, String name) {
    try {
      Field field = object.getClass().getDeclaredField(name);
      field.setAccessible(true);
      return field.get(object);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }
}
