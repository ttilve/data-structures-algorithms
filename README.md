# Data Structures and Algorithms

Java exercises from the **Data Structures and Algorithms** course at ITBA (Instituto Tecnológico de Buenos Aires), 2nd semester 2026. Everything lives in a single Maven project, with one package per topic.

![Binary search tree drawn by the JavaFX viewer](docs/bst-viewer.png)

## Contents

All packages are under `ar.edu.itba.eda`.

| Package | What it covers |
|---------|----------------|
| `timer` | An elapsed-time timer written three ways: by hand, with Joda-Time and with `java.time` |
| `complexity` | Finding the maximum in O(n) versus sorting first in O(n log n), with measured times |
| `strings` | Soundex, Levenshtein distance (full matrix, and a version with O(min(n, m)) space) and q-grams |
| `strings.products` | Product matcher that picks the best score among Soundex, Metaphone, Levenshtein and q-grams |
| `search` | Full-text search with Apache Lucene: index builder, searcher and analyzers |
| `index` | Sorted array index that allows duplicates: binary search, range queries, and growth and shrinking in chunks |
| `sorting` | Quicksort, in place |
| `generics` | Generic array on top of `Object[]` |
| `lists` | Sorted linked list (iterative, recursive and node-delegated removal) and an in-place relinking exercise on groups of four nodes |
| `trees.expression` | Expression tree: parses fully parenthesized infix expressions, prints the three traversals and evaluates with variables |
| `trees.bst` | Generic binary search tree: insertion, deletion, traversals, in-order and by-level iterators, occurrence count |
| `trees.bst.gui` | JavaFX viewer for the tree |
| `trees.morse` | Morse decoder that walks a binary tree |
| `graphs` | Adjacency-list graphs: simple or multi, directed or not, weighted or not, with or without self-loops. Degrees, vertex and edge removal, BFS and DFS |
| `graphs.center` | Center of an unweighted graph, from the BFS eccentricity of each vertex |
| `exam1` | Midterm exercises: intersection of two index ranges, and extracting runs from a linked list |

## Running it

Requires JDK 11 or later and Maven.

```bash
# Run the tests
mvn test

# Run any demo
mvn compile exec:java -Dexec.mainClass=ar.edu.itba.eda.graphs.GraphDemo

# Open the tree viewer
mvn compile javafx:run
```

For the Lucene example, build the index first and then search it (run both from the project root; the sample documents are in `data/lucene/docs`):

```bash
mvn compile exec:java -Dexec.mainClass=ar.edu.itba.eda.search.IndexBuilder
mvn compile exec:java -Dexec.mainClass=ar.edu.itba.eda.search.TheSearcher
```

`complexity.Performance` allocates an array of 900 million integers, so it needs about 4 GB of heap (`MAVEN_OPTS=-Xmx5g`).

Code comments are in Spanish.

## Credits

Some exercises start from code provided by the course staff, such as interfaces, the graph builder and factory, the JavaFX drawing classes and the Lucene examples.

## Author

Thomas Tilve
