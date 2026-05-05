package com.linkedlist.singly.dineshds.graph;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class GraphList {
    LinkedList<Integer>[] adj;
    int V; //Vertices
    int E; //Edges

    public GraphList(int nodes) {
        this.V = nodes;
        this.E = 0;
        this.adj = new LinkedList[nodes];
        for (int v = 0; v < V; v++) {
            adj[v] = new LinkedList<>();
        }
    }

    public void addEdges(int u, int v) {
        this.adj[u].add(v);
        this.adj[v].add(u);
        E++;
    }

    public void bfs(int s) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        visited[s] = true;
        queue.offer(s);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(u + " ");
            for (int v : adj[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }
    }

    public void dfs(int s) {
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();
        stack.push(s);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (!visited[u]) {
                visited[u] = true;
                System.out.print(u + " ");
                for (int v : adj[u]) {
                    if (!visited[v]) {
                        stack.push(v);
                    }
                }
            }
        }
    }

    public void recursiveDFS() {
        boolean[] visited = new boolean[V];
        for (int v = 0; v < V; v++) {
            if (!visited[v]) {
                recursiveDFS(v, visited);
            }
        }
    }

    private void recursiveDFS(int v, boolean[] visited) {
        visited[v] = true;
        System.out.println(v + " ");
        for (int w : adj[v]) {
            if (!visited[w]) {
                recursiveDFS(w, visited);
            }
        }
    }

    public void dfsComponents() {
        boolean[] visited = new boolean[V];
        int[] compId = new int[V];
        int count = 0;
        for (int v = 0; v < V; v++) {
            if (!visited[v]) {
                dfsComponents(v, visited, compId, count);
                count++;
            }
        }
    }

    private void dfsComponents(int v, boolean[] visited, int[] compId, int count) {
        visited[v] = true;
        compId[v] = count;
        for (int w : adj[v]) {
            if (!visited[w]) {
                dfsComponents(w, visited, compId, count);
            }
        }
    }

    public int Island(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int noOfIsland = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[m][n]) {
                    dfs(grid, i, j, visited);
                }
            }
        }
        return noOfIsland;
    }

    private void dfs(char[][] grid, int row, int col, boolean[][] visited) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length ||
                visited[row][col] || grid[row][col] == '0') {
            return;
        }
        visited[row][col] = true;
        dfs(grid, row, col - 1, visited);
        dfs(grid, row - 1, col, visited);
        dfs(grid, row, col + 1, visited);
        dfs(grid, row + 1, col, visited);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(V + "vertices" + E + "Edges" + "\n");
        for (int v = 0; v < V; v++) {
            sb.append(v + ": ");
            for (int w : adj[v]) {
                sb.append(w + " ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }


    public static void main(String[] args) {
        GraphList list = new GraphList(5);
        list.addEdges(0, 1);
        list.addEdges(1, 2);
        list.addEdges(2, 3);
        list.addEdges(3, 0);
        list.addEdges(2, 4);
        //list.bfs(0);
        list.dfs(0);
        // System.out.println(list);
    }
}
