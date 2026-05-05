package com.linkedlist.singly.dineshds.queue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class GenerateBinaryNumbers {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(binaryNumbers(5)));
    }
    public static String[] binaryNumbers(int n) {
        String[] result = new String[n];
        Queue<String> queue = new LinkedList();
        queue.offer("1");
        for (int i = 0; i < n; i++) {
            result[i] = queue.poll();
            String s1 = result[i] + "0";
            String s2 = result[i] + "1";
            queue.offer(s1);
            queue.offer(s2);
        }
        return result;
    }
}
