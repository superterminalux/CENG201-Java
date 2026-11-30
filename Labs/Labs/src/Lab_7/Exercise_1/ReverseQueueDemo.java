package Lab_7.Exercise_1;

public class ReverseQueueDemo {

    // Reverses queue1 into queue2 using recursion.
    public static void reverseQueue(Queue queue1, Queue queue2) {

        // Base case: stop recursion when queue1 has no elements left.
        if (queue1.isEmpty()) {
            return;
        }

        // Remove the front element and keep it in this method call.
        int value = queue1.dequeue();

        // Call the method again for the remaining elements.
        reverseQueue(queue1, queue2);

        // Add the saved element to queue2 while returning from recursion.
        queue2.enqueue(value);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        // Insert initial values into queue1.
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        // Reverse the queue recursively.
        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}