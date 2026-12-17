package model;

public class Passenger {

    // Defines basic variables
    private int passengerId;
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;

    // Constructor Method
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // Getter Methods

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public int getBoardingGroup() {
        return boardingGroup;
    }

    // Prints passenger details
    @Override
    public String toString() {
        return String.format("%-5d | %-18s | %-8s | %-10s | Group %d", passengerId, name, flightNumber, ticketClass, boardingGroup);
    }
}

