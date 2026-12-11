/**
 * BracketStack.java
 * Linked-list based stack implementation for characters.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        26.10.26
 */

package Exercise_1;

public class BracketStack {

    private class Node {
        char data; // Stores a single bracket character
        Node next; // Points to the next node below in the stack

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // Points to the top element of the stack

    public BracketStack() {
        top = null;
    }

    // Adds an element to the top of the stack
    public void push(char value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // Removes and returns the top element of the stack
    public char pop() {
        if (isEmpty()) {
            return '\0'; // Return null character if the stack is empty
        }
        char removedData = top.data;
        top = top.next;
        return removedData;
    }

    // Returns the top element without removing it
    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return top.data;
    }

    // Checks whether the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
}