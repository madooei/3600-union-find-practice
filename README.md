# Disjoint Sets and Union-Find — Practice

Two practice problems on union-find. The first builds `UnionFind`, a disjoint set on the elements `0` to `n - 1` that keeps its parents and sizes in arrays, with a recursive `find` and a `count` of the sets. The second uses it to count the connected components of a graph given as a list of edges. Each problem has a JUnit suite and a demo.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      practice/
        UnionFind.java                # union-find on 0 to n - 1, with arrays
        Components.java               # counting connected components with UnionFind
      demo/
        UnionFindDemo.java
        ComponentsDemo.java
    test/
      practice/
        UnionFindTest.java
        ComponentsTest.java
  scripts/
    test.sh                           # compile and run the JUnit tests
    run.sh                            # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh practice.UnionFindTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.UnionFindDemo` — compiles everything and runs that one demo. Every class you implement has its own demo.

## Contents

- `practice.UnionFind` — the parent of each element and the size of each tree are in arrays, and a field holds the number of sets. `find` is recursive and points every element on its path straight at the root. `union` puts the root of the smaller tree under the root of the larger one.
- `practice.Components` — `countComponents` makes a `UnionFind` with one element per vertex, merges the sets of the endpoints of every edge, and returns the count.
- `practice.UnionFindTest` and `practice.ComponentsTest` — the tests for the two problems.
- `demo.UnionFindDemo` — runs the unions Kruskal's algorithm makes on the graph from the chapter on minimum spanning trees.
- `demo.ComponentsDemo` — runs `countComponents` on the three examples from the problem.
