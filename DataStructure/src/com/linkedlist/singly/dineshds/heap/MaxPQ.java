package com.linkedlist.singly.dineshds.heap;

public class MaxPQ {
    private Integer heap[];
    private int n;

    public MaxPQ(int capacity) {

        heap = new Integer[capacity + 1];
        n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    public void insert(int x) {
        if (n == heap.length - 1) {
            resize(2 * heap.length);
        }
        n++;
        heap[n] = x;
        swim(n);
    }

    public int deleteMax() {
        int max = heap[1];
        swap(1, n);
        n--;
        sink(1);
        return max;
    }

    private void sink(int k) {
        while (2 * k <= n) {
            int j = 2 * k;
            if (j < n && heap[j] < heap[j + 1]) {
                j++;
            }
            if (heap[k] < heap[j]) {
                break;
            }
            swap(k, j);
            k = j;
        }
    }

    private void swim(int k) {
        while (k > n && heap[k / 2] < heap[k]) {
            swap(heap[k / 2], heap[k]);
            k = k / 2;
        }
    }

    private void swap(Integer a, Integer b) {
        Integer temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }

    private void resize(int capacity) {
        Integer temp[] = new Integer[capacity];
        for (int i = 0; i < heap.length; i++) {
            temp[i] = heap[i];
        }
        heap = temp;
    }

    public static void main(String[] args) {
        MaxPQ maxPQ = new MaxPQ(3);
        System.out.println(maxPQ.isEmpty());
        System.out.println(maxPQ.size());
    }

}
