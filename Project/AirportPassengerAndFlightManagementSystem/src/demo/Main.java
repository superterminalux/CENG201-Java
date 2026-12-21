package demo;

import model.BoardingRecord;
import model.BoardingRequest;
import model.Passenger;
import system.AirportSystem;

public class Main {

    public static void main(String[] args) {

        AirportSystem system = new AirportSystem();

        // Adds 10 passengers
        system.addPassenger(new Passenger(101, "Yaren ALKAN", "TK1821", "Business", 1));
        system.addPassenger(new Passenger(102, "Kaan AKINCI", "PC2190", "Economy", 3));
        system.addPassenger(new Passenger(103, "Marcus VANCE", "EK122", "First", 1));
        system.addPassenger(new Passenger(104, "Defne ARSLAN", "LH1301", "Economy", 2));
        system.addPassenger(new Passenger(105, "Burak SAHIN", "TK2154", "Business", 2));
        system.addPassenger(new Passenger(106, "Selin KAYA", "TK1821", "First", 1));
        system.addPassenger(new Passenger(107, "Emre YILMAZ", "PC2190", "Economy", 1));
        system.addPassenger(new Passenger(108, "Zeynep DEMIR", "LH1301", "Business", 1));
        system.addPassenger(new Passenger(109, "Mert OZTURK", "EK122", "Economy", 2));
        system.addPassenger(new Passenger(110, "Ece CELIK", "TK2154", "First", 2));

        // Adds 5 boarding requests
        system.addBoardingRequest(new BoardingRequest(101, "TK1821", 1005L));
        system.addBoardingRequest(new BoardingRequest(102, "PC2190", 1008L));
        system.addBoardingRequest(new BoardingRequest(103, "EK122", 1012L));
        system.addBoardingRequest(new BoardingRequest(104, "LH1301", 1015L));
        system.addBoardingRequest(new BoardingRequest(105, "TK2154", 1019L));

        // Adds 2 boarding records
        system.addBoardingRecord(new BoardingRecord(106, "TK1821", 950L));
        system.addBoardingRecord(new BoardingRecord(107, "PC2190", 955L));

        // Processes 4 boarding requests
        System.out.println("--- Processing Boarding Requests (Count: 4) ---");
        for (int i = 0; i < 4; i++) {
            BoardingRecord processed = system.processBoardingRequest();
            if (processed != null) {
                System.out.println(processed + " : Boarded");
            }
        }

        // Print final system
        system.finalPrintSystem();

        // Sort and print passengers by ticketClass (Merge Sort)
        System.out.println("\n--- Sorted Passenger List (By Ticket Class) ---");
        system.sortAndPrintPassengers();
    }
}