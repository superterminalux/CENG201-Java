/**
 * Queue.java
 * Generic linear queue implementation using an array.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_1;

public class Queue<T> {

    private T[] items;
    private int front; // Index of the first element in the queue
    private int rear;  // Index of the last element in the queue
    private int count; // Number of elements currently in the queue

    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        items = (T[]) new Object[capacity];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Inserts a new element at the rear of the queue
    public void enqueue(T value) {
        if (isFull()) {
            System.out.println("Queue is full!");
            return;
        }

        rear++;
        items[rear] = value;
        count++;
    }

    // Removes and returns the element at the front of the queue
    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        T removedValue = items[front];
        items[front] = null; // Clear the reference for garbage collection
        front++;
        count--;
        return removedValue;
    }

    // Returns the front element without removing it
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return items[front];
    }

    // Checks whether the queue has no elements
    public boolean isEmpty() {
        return count == 0;
    }

    // Checks whether the queue has reached its capacity
    public boolean isFull() {
        return count == items.length;
    }

    // Returns the current number of elements
    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < count; i++) {
            int index = front + i;
            result.append(items[index]);

            if (i < count - 1) {
                result.append(", ");
            }
        }

        result.append("]");
        return result.toString();
    }
}