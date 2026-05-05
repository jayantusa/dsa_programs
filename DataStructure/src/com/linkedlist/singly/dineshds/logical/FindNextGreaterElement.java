package com.linkedlist.singly.dineshds.logical;

import java.util.Stack;

public class FindNextGreaterElement {
    public static void main(String[] args) {

    }

    public int[] nextGreaterElement(int[] array) {
        int[] result = new int[array.length];
        Stack<Integer> stack = new Stack();
        for (int i = array.length - 1; i >= 0; i--) {
            if (!stack.isEmpty()) {
                while (!stack.isEmpty() && (stack.peek() <= array[i])) {
                    stack.pop();
                }
            }
            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }
            stack.push(array[i]);
        }
        return result;
    }
}
