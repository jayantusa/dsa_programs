package com.linkedlist.singly.dineshds.linkedlist;

import java.util.NoSuchElementException;

public class CircularSinglyLinkedList {
    private ListNode last;
    private int length;

    private class ListNode {
        private ListNode next;
        private int data;

        ListNode(int data) {
            this.data = data;
        }
    }

    public CircularSinglyLinkedList() {
        last = null;
        length = 0;
    }

    public int length() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void traverseAndPrint() {
        if (last == null) {
            return;
        }
        ListNode first = last.next;
        while (first != last) {
            System.out.print(first.data + " ");
            first = first.next;
        }
        System.out.print(first.data + " ");
    }

    public void insertFirst(int value) {
        ListNode node = new ListNode(value);
        if (last == null) {
            last = node;
        } else {
            node.next = last.next;
        }
        last.next = node;
        length++;

    }

    public void insertLast(int value) {
        ListNode node = new ListNode(value);
        if (last == null) {
            last = node;
            last.next = last;
        } else {
            node.next = last;
            last.next = node;
            last = node;
        }
        length++;
    }

    public ListNode removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        ListNode temp = last.next;
        if (last.next == last) {
            last = null;
        } else {
            last.next = temp.next;
        }
        temp.next = null;
        length--;
        return temp;
    }

    public void createCircularLinkedList() {
        ListNode first = new ListNode(1);
        ListNode second = new ListNode(5);
        ListNode third = new ListNode(10);
        ListNode fourth = new ListNode(15);
        ListNode fifth = new ListNode(20);

        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        fifth.next = first;

        last = fifth;
    }

    public static void main(String[] args) {
        CircularSinglyLinkedList circularSinglyLinkedList = new CircularSinglyLinkedList();
        circularSinglyLinkedList.createCircularLinkedList();
        circularSinglyLinkedList.insertFirst(100);
        circularSinglyLinkedList.insertFirst(200);
        circularSinglyLinkedList.traverseAndPrint();
        circularSinglyLinkedList.removeFirst();
        circularSinglyLinkedList.removeFirst();
        System.out.println("\n");
        circularSinglyLinkedList.traverseAndPrint();
    }

}
