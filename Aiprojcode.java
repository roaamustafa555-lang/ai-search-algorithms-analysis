package aiproj;

import java.util.*;

public class Aiproj {

    // --- Data Structure ---
    static class Node {
        String name;
        int depth;
        boolean isGoal;
        Node parent; // Reference to the previous node to trace the final path
        List<Node> children = new ArrayList<>();

        Node(String name, int depth, Node parent) {
            this.name = name;
            this.depth = depth;
            this.parent = parent;
        }
    }

    // --- Environment Setup ---
    public static class TreeGenerator {
        int b, d, m;
        String goalPos;
        int totalCreatedInTree = 0; // Total nodes created during initial tree setup
        boolean goalPlaced = false;

        public TreeGenerator(int b, int d, int m, String goalPos) {
            this.b = b;
            this.d = d;
            this.m = m;
            this.goalPos = goalPos;
        }

        public Node generate() {
            totalCreatedInTree = 0;
            goalPlaced = false;
            return build(0, null);
        }

        //Recursive method to build the tree structure
        private Node build(int currentDepth, Node parent) {
            Node node = new Node("N" + (totalCreatedInTree++), currentDepth, parent);

            if (currentDepth >= m) return node; // Stop if we reach max depth

            int goalIndex = -1;
            // Determine where to put the goal node based on user input
            if (currentDepth + 1 == d && !goalPlaced) {
                if (goalPos.equalsIgnoreCase("left")) goalIndex = 0;
                else if (goalPos.equalsIgnoreCase("right")) goalIndex = b - 1;
                else goalIndex = new Random().nextInt(b);
            }

            for (int i = 0; i < b; i++) {
                Node child = build(currentDepth + 1, node);
                if (i == goalIndex && !goalPlaced) {
                    child.isGoal = true;
                    goalPlaced = true;
                }
                node.children.add(child);
            }
            return node;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("=== Search Tree Project (AI) ===");

            // Input parameters from the user
            System.out.print("Enter Branching Factor (b): ");
            int b = input.nextInt();
            System.out.print("Enter Goal Depth (d): ");
            int d = input.nextInt();
            System.out.print("Enter Maximum Depth (m): ");
            int m = input.nextInt();
            System.out.print("Enter Goal Position (left/right/random): ");
            String pos = input.next();

            // Create the tree environment
            TreeGenerator gen = new TreeGenerator(b, d, m, pos);
            Node root = gen.generate();

            System.out.println("\n[System] Tree generation complete.");
            System.out.println("Total nodes physically created: " + gen.totalCreatedInTree);

            // Execute the two search strategies
            runBFS(root);
            runDFS(root);
            
        } catch (Exception e) {
            System.err.println("Error: Please make sure to enter valid numbers.");
        }
    }

    // --- BFS Implementation ---
    public static void runBFS(Node root) {
        long startTime = System.nanoTime();
     
        Queue<Node> waitingList = new LinkedList<>(); 
        waitingList.add(root);

        int visitedCount = 0; // Nodes actually popped and checked
        int maxWaitingSize = 0; // Largest size the waiting list reached (Memory usage)
        int generatedDuringSearch = 1; // Root is the first node discovered

        while (!waitingList.isEmpty()) {
            maxWaitingSize = Math.max(maxWaitingSize, waitingList.size());
            Node current = waitingList.poll();
            visitedCount++;

            if (current.isGoal) {
                long endTime = System.nanoTime();
                double time = (endTime - startTime) / 1_000_000.0;
                printResults("BFS", current, visitedCount, generatedDuringSearch, maxWaitingSize, time);
                return;
            }

            // Explore neighbors (children)
            for (Node child : current.children) {
                waitingList.add(child);
                generatedDuringSearch++; 
            }
        }
    }

    // --- DFS Implementation ---
    public static void runDFS(Node root) {
        long startTime = System.nanoTime();
        
        Stack<Node> waitingStack = new Stack<>(); 
        waitingStack.push(root);

        int visitedCount = 0;
        int maxWaitingSize = 0;
        int generatedDuringSearch = 1;

        while (!waitingStack.isEmpty()) {
            maxWaitingSize = Math.max(maxWaitingSize, waitingStack.size());
            Node current = waitingStack.pop();
            visitedCount++;

            if (current.isGoal) {
                long endTime = System.nanoTime();
                double time = (endTime - startTime) / 1_000_000.0;
                printResults("DFS", current, visitedCount, generatedDuringSearch, maxWaitingSize, time);
                return;
            }

            // Push children in reverse order to ensure the left-most child is popped first
            for (int i = current.children.size() - 1; i >= 0; i--) {
                waitingStack.push(current.children.get(i));
                generatedDuringSearch++;
            }
        }
    }

    // --- Result Reporting ---
    private static void printResults(String algo, Node goalNode, int visited, int generated, int maxWaiting, double t) {
        System.out.println("\n--- " + algo + " Execution Summary ---");
        System.out.println("Nodes Visited (Explored)  : " + visited);
        System.out.println("Nodes Generated (Found)   : " + generated);
        System.out.println("Max Size of Waiting List  : " + maxWaiting); 
        
        // Path Reconstruction: Moving from goal to root using parent references
        List<String> path = new ArrayList<>();
        Node temp = goalNode;
        while (temp != null) {
            path.add(0, temp.name);
            temp = temp.parent;
        }
        System.out.println("Solution Path             : " + String.join(" -> ", path));

        // Optimality logic 
        boolean isOptimal = algo.equals("BFS") || goalNode.depth <= 1;
        System.out.println("Is Path Optimal?          : " + (isOptimal ? "Yes (Shallowest path found)" : "No (Might not be the shortest)"));
        System.out.printf("Time Taken                : %.4f ms\n", t);
    }
}