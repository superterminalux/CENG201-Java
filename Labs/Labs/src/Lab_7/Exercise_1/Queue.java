package Lab_7.Exercise_1;

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Adds a new node at the end of the queue.
    public void enqueue(int value) {
        Node newNode = new Node(value);

        // If the queue is empty, the new node becomes both front and rear.
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            // Connect the current rear to the new node and update rear.
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Removes and returns the front element of the queue.
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }

        // Save the front data before moving the front pointer.
        int removedValue = front.data;
        front = front.next;

        // If the queue becomes empty, rear should also be null.
        if (front == null) {
            rear = null;
        }

        return removedValue;
    }

    // Checks if the queue has no elements.
    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}