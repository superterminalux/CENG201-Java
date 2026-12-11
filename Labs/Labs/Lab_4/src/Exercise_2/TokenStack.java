/**
 * TokenStack.java
 * Linked-list based stack implementation for String tokens (numbers and operators).
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        26.10.26
 */

package Exercise_2;

public class TokenStack {

    private class Node {
        String data; // Stores a number or an operator as a String
        Node next;   // Points to the next node in the stack

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // Points to the top element of the stack

    public TokenStack() {
        top = null;
    }

    // Adds a new token to the top of the stack
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // Removes and returns the top token from the stack
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String removedData = top.data;
        top = top.next;
        return removedData;
    }

    // Checks whether the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
}