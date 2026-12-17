package datastructures;

import model.BoardingRequest;

public class BoardingQueue {

    // Defines queue
    private class Node {
        BoardingRequest data;
        Node next;

        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    // Defines basic variables as private
    private Node front;
    private Node rear;
    private int size;

    public BoardingQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    // Adds a boarding request to the end of the queue
    public void enqueue(BoardingRequest req) {
        Node newNode = new Node(req);

            if (isEmpty()){
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        size++;
    }

    // Removes and returns the front of the queue
    public BoardingRequest dequeue() {
        if (isEmpty()) {
            return null;
        }

        BoardingRequest removed = front.data;
        front = front.next;

        // If the queue becomes empty, reset rear too
        if (front == null) {
            rear = null;
        }

        size--;
        return removed;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    // Prints all requests in the queue
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Boarding queue is empty.");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}