package graph;

import java.util.*;

public class Graph {

    private Map<Integer, List<Integer>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    // ADD VERTEX
    public void addVertex(int node) {

        adjList.putIfAbsent(node, new ArrayList<>());
    }

    // ADD EDGE
    public void addEdge(int source, int destination) {

        adjList
                .computeIfAbsent(source,
                        k -> new ArrayList<>())
                .add(destination);

        adjList.putIfAbsent(destination,
                new ArrayList<>());
    }

    // DISPLAY GRAPH
    public void displayGraph() {

        System.out.println("\n===== COURSE PREREQUISITE GRAPH =====");

        List<Integer> nodes = new ArrayList<>(adjList.keySet());
        Collections.sort(nodes);

        for (Integer node : nodes) {

            System.out.print(node + " -> ");

            List<Integer> neighbours = adjList.get(node);

            if (neighbours == null || neighbours.isEmpty()) {
                System.out.println("No Prerequisites");
            } else {
                System.out.println(neighbours);
            }
        }
    }

    // CYCLE DETECTION
    public boolean hasCycle() {

        Set<Integer> visited = new HashSet<>();
        Set<Integer> recursionStack = new HashSet<>();

        for (Integer node : adjList.keySet()) {

            if (hasCycleUtil(node, visited, recursionStack))
                return true;
        }

        return false;
    }

    private boolean hasCycleUtil(int node,
                                 Set<Integer> visited,
                                 Set<Integer> recursionStack) {

        if (recursionStack.contains(node))
            return true;

        if (visited.contains(node))
            return false;

        visited.add(node);
        recursionStack.add(node);

        for (int neighbour : adjList.getOrDefault(node, new ArrayList<>())) {

            if (hasCycleUtil(neighbour,
                    visited,
                    recursionStack))
                return true;
        }

        recursionStack.remove(node);

        return false;
    }

    // TOPOLOGICAL SORT
    public void topologicalSort() {

        Stack<Integer> stack = new Stack<>();
        Set<Integer> visited = new HashSet<>();

        for (Integer node : adjList.keySet()) {

            if (!visited.contains(node))
                topoUtil(node, visited, stack);
        }

        System.out.println("\nRecommended Course Order:");

        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }

        System.out.println();
    }

    private void topoUtil(int node,
                          Set<Integer> visited,
                          Stack<Integer> stack) {

        visited.add(node);

        for (int neighbour : adjList.getOrDefault(node, new ArrayList<>())) {

            if (!visited.contains(neighbour))
                topoUtil(neighbour, visited, stack);
        }

        stack.push(node);
    }
}