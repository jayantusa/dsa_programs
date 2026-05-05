package com.linkedlist.singly.dineshds.graph;

public class Graph {

    private int[][] adjMatrix;

    public Graph(int vertex) {
        this.adjMatrix = new int[vertex][vertex];
    }

    public void addEdges(int u, int v) {
        this.adjMatrix[u][v] = 1;
        this.adjMatrix[v][u] = 1;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(4);
        graph.addEdges(0, 1);
        graph.addEdges(1, 2);
        graph.addEdges(2, 3);
        graph.addEdges(3, 0);
    }
}
