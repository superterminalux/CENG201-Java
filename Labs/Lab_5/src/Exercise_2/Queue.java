/**
 * Queue.java
 * Singly linked list implementation of the bank waiting queue.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_2;

public class Queue {

    private Node front; // First customer in the waiting line
    private Node rear;  // Last customer in the waiting line
    private int size;   // Current number of waiting customers

    public Queue() {
        front = null;
        rear = null;
        size = 0;
    }

    // Adds a customer to the end of the waiting queue
    public void enqueue(String customerName) {
        Node newNode = new Node(customerName);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Removes and returns the customer at the front of the queue
    public String dequeue() {
        if (isEmpty()) {
            return null;
        }

        String removedCustomer = front.customerName;
        front = front.next;

        // If the queue becomes empty, reset rear to null as well
        if (front == null) {
            rear = null;
        }

        size--;
        return removedCustomer;
    }

    // Checks whether the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Returns the number of customers in the queue
    public int size() {
        return size;
    }

    // Displays all customers currently waiting in the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.print(current.customerName);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}