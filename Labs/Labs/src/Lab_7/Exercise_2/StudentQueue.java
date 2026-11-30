package Lab_7.Exercise_2;

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // Checks whether the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }

    // Adds a student to the rear of the queue.
    public void enqueue(Student s) {
        Node newNode = new Node(s);

        // If the queue is empty, both front and rear point to the new node.
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            // Link the current rear to the new node and move rear forward.
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Removes and returns the student at the front of the queue.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        // Save the front student before moving the front pointer.
        Student removedStudent = front.data;
        front = front.next;

        // If the queue becomes empty, rear must also be set to null.
        if (front == null) {
            rear = null;
        }

        return removedStudent;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
