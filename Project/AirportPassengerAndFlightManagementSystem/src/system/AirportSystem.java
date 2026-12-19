package system;

import datastructures.BoardingQueue;
import datastructures.BoardingStack;
import datastructures.PassengerList;
import model.BoardingRecord;
import model.BoardingRequest;
import model.Passenger;

public class AirportSystem {

    // Defines basic requirements
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    public AirportSystem() {

        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();

    }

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

    // TODO: implement addBoardingRequest, addBoardingRecord, processBoardingRequest, then print methods, and sortAndPrintPassengers

}