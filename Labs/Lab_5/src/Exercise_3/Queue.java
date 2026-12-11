/**
 * Queue.java
 * Circular array-based queue implementation for characters.
 *
 * Your Name:        _________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_3;

public class Queue {

    private char[] items;
    private int front;
    private int rear;
    private int count;

    public Queue(int capacity) {
        items = new char[capacity];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Inserts a character using circular indexing
    public void enqueue(char value) {
        if (isFull()) {
            System.out.println("Queue is full!");
            return;
        }
        rear = (rear + 1) % items.length;
        items[rear] = value;
        count++;
    }

    // Removes and returns the front character using circular indexing
    public char dequeue() {
        if (isEmpty()) {
            return '\0';
        }
        char removedChar = items[front];
        front = (front + 1) % items.length;
        count--;
        return removedChar;
    }

    // Returns the front character without removing it
    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return items[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == items.length;
    }

    public int size() {
        return count;
    }
}