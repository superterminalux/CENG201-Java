/**
 * Node.java
 * Represents a customer in the linked-list queue.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_2;

public class Node {

    String customerName; // Stores the customer's name
    Node next;           // Points to the next customer in the queue

    public Node(String customerName) {
        this.customerName = customerName;
        this.next = null;
    }
}