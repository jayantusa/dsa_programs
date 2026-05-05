package com.linkedlist.singly.dineshds.stack;

import java.util.NoSuchElementException;

public class Stack {
    ListNode top;
    int length;

    private class ListNode {
        private int data;
        private ListNode next;

        ListNode(int data) {
            this.data = data;
        }
    }

    public Stack() {
        top = null;
        length = 0;
    }

    public int length() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void push(int value) {
        ListNode temp = new ListNode(value);
        temp.next = top;
        top = temp;
        length++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is Empty");
        }
        int data = top.data;
        top = top.next;
        length--;
        return data;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is Empty");
        }
        return top.data;
    }

    public void printStack() {
        while (top != null) {
            System.out.print(top.data + " ");
            top = top.next;
        }
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
       //stack.printStack();
        int data= stack.pop();
        System.out.println(data);
        stack.printStack();
    }
}
