package datastructures;

import model.BoardingRecord;

public class BoardingStack {

    // Defines stack node
    private class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    // Defines basic variables as private
    private Node top;
    private int size;

    public BoardingStack() {
        top = null;
        size = 0;
    }

    // Adds a new boarding record to the top of the stack
    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // Removes and returns the top boarding record from the stack
    public BoardingRecord pop() {
        if (isEmpty()) {
            return null;
        }

        BoardingRecord removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

    // Returns the top boarding record without removing it
    public BoardingRecord peek() {
        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    // Prints all boarding records from top (most recent) to bottom
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Boarding history is empty.");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}