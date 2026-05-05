package com.linkedlist.singly.graph;

import java.util.ArrayList;

public class Graph {

    ArrayList<Vertex> vertices;
    ArrayList<Edge> edges;

    public Graph(ArrayList<Vertex> vertices, ArrayList<Edge> edges) {
        this.vertices = vertices;
        this.edges = edges;
    }

    public Vertex insertVertex(int data) {
        Vertex v = new Vertex(data);
        vertices.add(v);
        v.setPosition(vertices.indexOf(v));
        return v;
    }

    public ArrayList<Vertex> vertices() {
        return vertices;
    }

    public Edge insertEdge(Vertex v, Vertex w, int data) {
        Edge e = new Edge(v, w, data);
        edges.add(e);
        e.setPosition(edges.indexOf(e));
        return e;
    }


    public static void main(String[] args) {

        Vertex w = new Vertex(23);
        Vertex x = new Vertex(24);
        Vertex y = new Vertex(25);
        Vertex z = new Vertex(26);
        ArrayList vertices = new ArrayList();
        vertices.add(w);
        vertices.add(x);
        vertices.add(y);
        vertices.add(z);

        Edge a = new Edge(x, w, 1);
        Edge b = new Edge(w, y, 2);
        Edge c = new Edge(y, z, 3);

        ArrayList edges = new ArrayList();
        edges.add(a);
        edges.add(b);
        edges.add(c);

        Graph g = new Graph(vertices, edges);

        System.out.println("Vertices Start:");
        for (Vertex v : g.vertices()) {
            System.out.println(v.getData());
        }
        System.out.println("vertices end");
        System.out.println(g);
        Vertex v = g.insertVertex(22);

        for (Vertex cv : g.vertices()) {
            System.out.println(cv.getData());
        }


        System.out.println(v);
    }
}
