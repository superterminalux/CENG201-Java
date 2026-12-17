package demo;

import datastructures.BoardingQueue;
import model.BoardingRequest;

public class Task2Demo {

    public static void main(String[] args) {

        BoardingQueue queue = new BoardingQueue();

        // Enqueue 8 boarding requests
        queue.enqueue(new BoardingRequest(101, "TK1821", 1005L));
        queue.enqueue(new BoardingRequest(102, "PC2190", 1008L));
        queue.enqueue(new BoardingRequest(103, "EK122", 1012L));
        queue.enqueue(new BoardingRequest(104, "LH1301", 1015L));
        queue.enqueue(new BoardingRequest(105, "TK2154", 1019L));
        queue.enqueue(new BoardingRequest(106, "TK1821", 1022L));
        queue.enqueue(new BoardingRequest(107, "PC2190", 1027L));
        queue.enqueue(new BoardingRequest(108, "EK122", 1030L));

        System.out.println("--- Initial Boarding Queue ---");
        queue.printQueue();
        System.out.println("Size of Queue is : " + queue.size());

        // Dequeue 3 requests
        System.out.println("\n--- Processing Boarding Requests (Count: 3) ---");
        for (int i = 0; i < 3; i++) {
            BoardingRequest next = queue.dequeue();
            if (next != null) {
                System.out.println(next + " : Boarded");
            } else {
                System.out.println("Boarding queue is empty.");
            }
        }

        // Print final queue
        System.out.println("\n--- Final Boarding Queue ---");
        queue.printQueue();
        System.out.println("Size of Queue is : " + queue.size());
    }
}