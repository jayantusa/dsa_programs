package com.linkedlist.singly.dineshds.linkedlist;

import java.util.NoSuchElementException;

public class DoublyLinkedList {

    private ListNode head;
    private ListNode tail;
    private int length;

    private class ListNode {
        private int data;
        private ListNode next;
        private ListNode previous;

        public ListNode(int data) {
            this.data = data;
        }
    }

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public int getLength() {
        return length;
    }

    public void printForward() {
        if (head == null) {
            return;
        }
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.print("null");
    }

    public void printBackward() {
        if (tail == null) {
            return;
        }
        ListNode temp = tail;
        while (temp != null) {
            System.out.print(temp.data + "--->");
            temp = temp.previous;
        }
        System.out.print("null");
    }

    public void insertFirst(int value) {
        ListNode node = new ListNode(value);
        if (isEmpty()) {
            tail = node;
        } else {
            head.previous = node;
        }
        node.next = head;
        head = node;
        length++;
    }

    public void insertLast(int value) {
        ListNode node = new ListNode(value);
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
            node.previous = tail;
        }
        tail = node;
        length++;
    }

    public ListNode deleteFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        ListNode temp = head;
        if (head == tail) {
            tail = null;
        } else {
            head.next.previous = null;
        }
        head = head.next;
        temp.next = null;
        length--;
        return temp;
    }

    public ListNode deleteLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        ListNode temp = tail;
        if (head == tail) {
            head = null;
        } else {
            tail.previous.next = null;
        }
        tail = tail.previous;
        temp.previous = null;
        length--;
        return temp;
    }

    public static void main(String[] args) {
        DoublyLinkedList doubly = new DoublyLinkedList();
        doubly.insertLast(10);
        doubly.insertLast(20);
        doubly.insertLast(30);
        doubly.insertLast(40);
        doubly.printForward();
        System.out.println("\n");
        //doubly.printBackward();
        doubly.deleteLast();
        doubly.printForward();
    }
}
