package com.linkedlist.singly.graph;

public class Edge {

    private int data;
    private int position;

    private Vertex v1, v2;

    public Edge(Vertex v1, Vertex v2, int data) {
        this.v1 = v1;
        this.v2 = v2;
        this.data = data;
    }


    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public Vertex getEndpoint1() {
        return v1;
    }


    public Vertex getEndpoint2() {
        return v2;
    }


}
