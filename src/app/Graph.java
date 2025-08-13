package app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {
    private Map<Integer, Set<Integer>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }


    public void addVertex(int vertex) {
        adjList.putIfAbsent(vertex, new HashSet<>());
    }


    public void addEdge(int source, int destination) {
        if (!adjList.containsKey(source)) {
            addVertex(source);
        }
        if (!adjList.containsKey(destination)) {
            addVertex(destination);
        }
        adjList.get(source).add(destination);
        adjList.get(destination).add(source); 
    }


    public void removeVertex(int vertex) {
        if (!adjList.containsKey(vertex)) return;


        for (Integer neighbor : adjList.get(vertex)) {
            adjList.get(neighbor).remove(vertex);
        }
        adjList.remove(vertex);
    }


    public void removeEdge(int source, int destination) {
        if (adjList.containsKey(source)) {
            adjList.get(source).remove(destination);
        }
        if (adjList.containsKey(destination)) {
            adjList.get(destination).remove(source);
        }
    }


    public boolean hasVertex(int vertex) {
        return adjList.containsKey(vertex);
    }


    public boolean hasEdge(int source, int destination) {
        return adjList.containsKey(source) && adjList.get(source).contains(destination);
    }


    public void printGraph() {
        for (var entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }


    public static void main(String[] args) {
        Graph graph = new Graph();


        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);


        graph.addEdge(1, 2);
        graph.addEdge(2, 3);

        System.out.println("Початковий граф:");
        graph.printGraph();


        System.out.println("Чи є вершина 2? " + graph.hasVertex(2));
        System.out.println("Чи є ребро 1-3? " + graph.hasEdge(1, 3));


        graph.removeEdge(1, 2);
        System.out.println("Після видалення ребра 1-2:");
        graph.printGraph();


        graph.removeVertex(3);
        System.out.println("Після видалення вершини 3:");
        graph.printGraph();
    }
}
