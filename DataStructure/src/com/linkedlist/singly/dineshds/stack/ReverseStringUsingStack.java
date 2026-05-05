package com.linkedlist.singly.dineshds.stack;

import java.util.Arrays;
import java.util.Stack;

public class ReverseStringUsingStack {
    public static void main(String[] args) {
        String str = "Jayant";
        Stack<Character> stack = new Stack<>();
        char[] chr = str.toCharArray();
        for (char ch : chr) {
            stack.push(ch);
        }

        for (int i = 0; i < str.length(); i++) {
            chr[i] = stack.pop();
        }
        System.out.println(Arrays.toString(chr));
    }
}
