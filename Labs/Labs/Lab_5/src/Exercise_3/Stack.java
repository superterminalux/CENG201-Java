/**
 * Stack.java
 * Array-based stack implementation for characters.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_3;

public class Stack {

    private char[] items;
    private int top; // Index of the top element in the stack

    public Stack(int capacity) {
        items = new char[capacity];
        top = -1; // -1 indicates an empty stack
    }

    // Adds a character to the top of the stack
    public void push(char value) {
        if (isFull()) {
            System.out.println("Stack is full!");
            return;
        }
        top++;
        items[top] = value;
    }

    // Removes and returns the top character
    public char pop() {
        if (isEmpty()) {
            return '\0';
        }
        char removedChar = items[top];
        top--;
        return removedChar;
    }

    // Returns the top character without removing it
    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return items[top];
    }

    // Checks whether the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Checks whether the stack is full
    public boolean isFull() {
        return top == items.length - 1;
    }
}