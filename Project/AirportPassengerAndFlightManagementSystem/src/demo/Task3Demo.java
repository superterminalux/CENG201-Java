package demo;

import datastructures.BoardingStack;
import model.BoardingRecord;

public class Task3Demo {

    public static void main(String[] args) {

        BoardingStack history = new BoardingStack();

        // Push 5 boarding records
        history.push(new BoardingRecord(101, "TK1821", 1045L));
        history.push(new BoardingRecord(102, "PC2190", 1048L));
        history.push(new BoardingRecord(103, "EK122", 1052L));
        history.push(new BoardingRecord(104, "LH1301", 1055L));
        history.push(new BoardingRecord(105, "TK2154", 1060L));

        System.out.println("--- Initial Boarding Stack ---");
        history.printStack();
        System.out.println("Size of Stack is : " + history.size());

        // Peek top record
        System.out.println("\n--- Top Boarding Record (Peek) ---");
        BoardingRecord topRecord = history.peek();
        if (topRecord != null) {
            System.out.println(topRecord + " : Top");
        } else {
            System.out.println("Boarding history is empty.");
        }

        // Pop 2 records (LIFO order)
        System.out.println("\n--- Popping Boarding Records (Count: 2) ---");
        for (int i = 0; i < 2; i++) {
            BoardingRecord removed = history.pop();
            if (removed != null) {
                System.out.println(removed + " : Removed");
            } else {
                System.out.println("Boarding history is empty.");
            }
        }

        // Print final stack
        System.out.println("\n--- Final Boarding Stack ---");
        history.printStack();
        System.out.println("Size of Stack is : " + history.size());
    }
}