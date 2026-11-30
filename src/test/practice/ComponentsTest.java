package practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests for counting the connected components of a graph with union-find. */
public class ComponentsTest {

  @Test
  public void loneVertexIsOneComponent() {
    int[][] edges = {};
    assertEquals(1, Components.countComponents(1, edges));
  }

  @Test
  public void verticesWithNoEdgesAreOneComponentEach() {
    int[][] edges = {};
    assertEquals(5, Components.countComponents(5, edges));
  }

  @Test
  public void oneEdgeJoinsTwoVertices() {
    int[][] edges = {{0, 1}};
    assertEquals(1, Components.countComponents(2, edges));
  }

  @Test
  public void vertexInNoEdgeIsAComponentByItself() {
    int[][] edges = {{0, 1}};
    assertEquals(2, Components.countComponents(3, edges));
  }

  @Test
  public void threeGroupsAreThreeComponents() {
    int[][] edges = {{0, 1}, {1, 2}, {3, 4}, {5, 6}};
    assertEquals(3, Components.countComponents(7, edges));
  }

  @Test
  public void edgeInsideAComponentDoesNotChangeTheCount() {
    // The triangle 0, 1, 2 is one component, and 3 is another.
    int[][] edges = {{0, 1}, {1, 2}, {0, 2}};
    assertEquals(2, Components.countComponents(4, edges));
  }

  @Test
  public void repeatedEdgeDoesNotChangeTheCount() {
    int[][] edges = {{0, 1}, {0, 1}};
    assertEquals(1, Components.countComponents(2, edges));
  }

  @Test
  public void edgeListedInBothDirectionsDoesNotChangeTheCount() {
    int[][] edges = {{0, 1}, {1, 0}};
    assertEquals(1, Components.countComponents(2, edges));
  }

  @Test
  public void edgeJoiningTwoComponentsMakesOne() {
    int[][] edges = {{0, 1}, {2, 3}, {1, 2}};
    assertEquals(1, Components.countComponents(4, edges));
  }

  @Test
  public void graphOfTheMinimumSpanningTreeChapterIsOneComponent() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 3}, {3, 5}, {4, 5}};
    assertEquals(1, Components.countComponents(6, edges));
  }

  @Test
  public void chainOfEdgesOnManyVerticesIsOneComponent() {
    int[][] edges = new int[999][];
    for (int x = 1; x < 1000; x++) {
      edges[x - 1] = new int[] {x - 1, x};
    }
    assertEquals(1, Components.countComponents(1000, edges));
  }
}
