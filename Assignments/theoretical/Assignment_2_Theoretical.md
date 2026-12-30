# Data Structure Assignment 2 - Theoretical Questions

**Name: Muhannad Alhazmi - Cyber Security - G3**

## Question: What are the differences between Adjacency List and Adjacency Matrix representation of a graph?

A graph has V vertices (nodes) and E edges. Both representations store the same graph, but in different ways:

- **Adjacency Matrix:** a V x V table. Cell (i, j) = 1 (or the edge weight) if there is an edge from i to j, otherwise 0.
- **Adjacency List:** for every vertex, a list of the vertices it is connected to (its neighbours/edges).

### Example (undirected graph with vertices 0, 1, 2, 3 and edges 0-1, 0-2, 1-2, 2-3)

Adjacency Matrix:

```
    0  1  2  3
0 [ 0  1  1  0 ]
1 [ 1  0  1  0 ]
2 [ 1  1  0  1 ]
3 [ 0  0  1  0 ]
```

Adjacency List:

```
0: 1, 2
1: 0, 2
2: 0, 1, 3
3: 2
```

---

## Differences

| Aspect | Adjacency Matrix | Adjacency List |
| --- | --- | --- |
| Representation | V x V array (table of 0/1 or weights) | Array/list of lists: each vertex stores its neighbours |
| Space complexity | O(V^2) - always, even if there are few edges | O(V + E) - only stores existing edges |
| Check if edge (u, v) exists | O(1) - just look at cell [u][v] | O(degree of u) - search u's list (O(E) worst case) |
| Add an edge | O(1) - set cell to 1/weight | O(1) amortised - append to u's list (and v's list if undirected) |
| Remove an edge | O(1) - set cell to 0 | O(degree) - find and remove from the list |
| List all neighbours of a vertex | O(V) - must scan the whole row, even empty cells | O(degree of u) - only the real neighbours are stored |
| Best graph type | Dense graphs (many edges, E close to V^2) | Sparse graphs (few edges, E much smaller than V^2) |
| Weighted graphs | Natural: cell stores the weight directly | Possible: each list entry stores (neighbour, weight) |
| Directed graph | Cell [i][j] may differ from [j][i] (asymmetric) | Edge stored only in the source vertex's list |
| Undirected graph | Matrix is symmetric ([i][j] = [j][i]) | Edge stored in both vertices' lists |
| BFS / DFS traversal cost | O(V^2) - scanning rows finds many non-edges | O(V + E) - visits only real edges |
| Implementation | Very simple: a 2D array | Slightly more work: lists per vertex |
| Memory behaviour | Fixed size, wastes space on large sparse graphs | Grows with the graph; efficient for large sparse graphs |

---

## When to use each one

- **Use an Adjacency Matrix** when the graph is dense, when V is small, or when you constantly need to check "is there an edge between u and v?" in O(1). It is also simple and fast for operations on all pairs (e.g. Floyd-Warshall uses it naturally).
- **Use an Adjacency List** when the graph is sparse or large (most real-world graphs: social networks, road maps, the web). It saves a lot of memory and makes traversals (BFS/DFS) much faster because it only follows real edges.

**Conclusion:** The adjacency matrix trades memory for O(1) edge checks, while the adjacency list trades a slightly slower edge check for memory proportional to V + E. In practice, the adjacency list is the default choice for large sparse graphs, and the matrix is preferred for small dense graphs.
