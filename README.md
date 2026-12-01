# AI Search Strategies: BFS vs. DFS

Java implementation of Breadth-First Search (BFS) and Depth-First Search (DFS) on a configurable search tree, with experiments comparing memory usage, visited/generated nodes, execution time, and path optimality.

## What the Project Does
- Builds a search tree using custom parameters: branching factor (`b`), goal depth (`d`), max depth (`m`), and goal position (`left`, `right`, or `random`).
- Runs both **BFS** (using a `Queue` / FIFO) and **DFS** (using a `Stack` / LIFO) on the generated tree.
- Reconstructs the path from root to goal using parent pointers.
- Tracks and prints performance metrics: nodes visited, nodes generated, max frontier/waiting list size, execution time in milliseconds, completeness, and whether the path is optimal.

## Summary of Test Results
In a test run with `b = 4`, `d = 6`, `m = 10`, and goal on the `right`:

| Metric | BFS | DFS |
| :--- | :--- | :--- |
| Data Structure | Queue (FIFO) | Stack (LIFO) |
| Nodes Visited | 1369 | 1030 |
| Nodes Generated | 5473 | 1045 |
| Max Waiting List Size | 4105 | 31 |
| Execution Time | ~3.27 ms | ~3.16 ms |
| Optimal Path | Yes | No |

Main takeaway: BFS uses much more memory as the frontier grows, while guaranteeing the shortest path in an unweighted tree. DFS uses far less memory, though it does not guarantee the shortest path.

## Built With
- Java (`Queue`, `LinkedList`, `Stack`, `ArrayList`)

## How to Run
1. Clone or download the project files.
2. Compile and run the Java program (replace `Main` with your main class name if different):
   ```bash
   javac Main.java
   java Main
