/**
 * QueueUsingArrayDemo.java
 * Tests the array-based Queue class with student names.
 *
 * Your Name:        _________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_1;

public class QueueUsingArrayDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        // Create a Queue object with capacity 10
        Queue<String> queue = new Queue<>(10);

        // Insert the first 10 student names into the queue
        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        // Display the original queue, its size, and the first student
        System.out.println("Original Queue: " + queue.toString());
        System.out.println("Queue Size: " + queue.size());
        System.out.println("First Student: " + queue.peek());
        System.out.println();

        // Remove three students and display their names
        System.out.println("Removing three students:");
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println();

        // Display the remaining queue and its final size
        System.out.println("Queue After Removal: " + queue.toString());
        System.out.println("Final Queue Size: " + queue.size());

        // QUESTION: If we try to add students[11] after removing 3 students:
        // queue.enqueue(students[11]);
        // System.out.println("Queue Size: " + queue.size());
        /*
         * ANSWER:
         * 1. Why it gives an error:
         *    This is a linear queue. After adding 10 students, rear is at index 9 (the end of the array).
         *    Removing 3 students reduces count to 7, so isFull() returns false.
         *    However, enqueue() increments rear to 10, which causes an ArrayIndexOutOfBoundsException.
         *
         * 2. How to fix it:
         *    Use a Circular Queue with the modulo operator (%):
         *    rear = (rear + 1) % items.length and front = (front + 1) % items.length.
         *    This allows rear to wrap around and reuse the empty spaces at the beginning of the array.
         */
    }
}