package system;

import datastructures.BoardingQueue;
import datastructures.BoardingStack;
import datastructures.PassengerList;
import model.BoardingRecord;
import model.BoardingRequest;
import model.Passenger;

public class AirportSystem {

    // Recalls and defines the passengerList & boardingQueue & BoardingStack again for this class
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    public AirportSystem() {
        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();

    }

    // Adds a new passenger if the passengerId is not exist
    public void addPassenger(Passenger passenger) {
        if (passenger == null) {
            return;
        }

        if (passengerList.findPassenger((passenger.getPassengerId())) != null) {
            System.out.println("Passenger ID : " + passenger.getPassengerId() + " : Already exists");
            return;
        }

        passengerList.addPassenger(passenger);
    }

    // Adds a boarding request to boardingQueue queue if passenger registered before
    public void addBoardingRequest(BoardingRequest request) {
        if (request == null) {
            return;
        }

        if (passengerList.findPassenger(request.getPassengerId()) == null) {
            System.out.println("Passenger ID : " + request.getPassengerId() + " : Not Registered");
            return;
        }

        boardingQueue.enqueue(request);
    }

    // Adds a boarding record to the top of boardingStack
    public void addBoardingRecord(BoardingRecord record) {
        if (record == null) {
            return;
        }

        boardingStack.push(record);
    }

    public BoardingRecord processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();

        if(request == null) {
            System.out.println("Boarding Queue is empty");
            return null;
        }

        BoardingRecord record = new BoardingRecord(request.getPassengerId(), request.getFlightNumber(), request.getRequestTime());
        boardingStack.push(record);

        return record;
    }

    // Prints all registered passengers at list -> linkedList
    public void printPassengers() {
        passengerList.printList();
    }

    // Prints all waiting boarding requests -> queue
    public void printBoardingQueue() {
        boardingQueue.printQueue();
        System.out.println("Size of Queue is : " + boardingQueue.size());
    }

    // Prints all complicated boardings -> stack
    public void printBoardingStack() {
        boardingStack.printStack();
        System.out.println("Size of Stack is : " + boardingStack.size());
    }

    // Sorts passengers with merge sorting and prints to the list
    public void sortAndPrintPassengers() {
        passengerList.sortByTicketClasses();
        passengerList.printList();
    }

    // Prints the current 3 datas
    public void finalPrintSystem() {
        System.out.println("\n--- Final Passenger List ---");
        printPassengers();

        System.out.println("\n--- Final Boarding Queue ---");
        printBoardingQueue();

        System.out.println("\n--- Final Boarding Stack ---");
        printBoardingStack();
    }

}