package demo;

import datastructures.PassengerList;
import model.Passenger;

public class Task1Demo {

    public static void main(String[] args) {

        PassengerList list = new PassengerList();

        // Add 5 passengers
        list.addPassenger(new Passenger(101, "Yaren ALKAN", "TK1821", "Business", 1));
        list.addPassenger(new Passenger(102, "Kaan AKINCI", "PC2190", "Economy", 3));
        list.addPassenger(new Passenger(103, "Marcus VANCE", "EK122", "First", 1));
        list.addPassenger(new Passenger(104, "Defne ARSLAN", "LH1301", "Economy", 2));
        list.addPassenger(new Passenger(105, "Burak SAHIN", "TK2154", "Business", 2));

        System.out.println("--- Initial Passenger List ---");
        list.printList();

        // Remove one passenger by ID
        System.out.println("\n--- Removing Passenger (ID: 103) ---");
        boolean removed = list.removePassenger(103);
        if (removed) {
            System.out.println("Passenger id : 103 | removed.");
        } else {
            System.out.println("Passenger id : 103 | not found.");
        }

        // Search for one passenger by ID
        System.out.println("\n--- Searching Passenger (ID: 104) ---");
        Passenger found = list.findPassenger(104);
        if (found != null) {
            System.out.println("Found: \n" + found);
        } else {
            System.out.println("Passenger not found.");
        }

        // Print final list
        System.out.println("\n--- Final Passenger List ---");
        list.printList();
    }
}