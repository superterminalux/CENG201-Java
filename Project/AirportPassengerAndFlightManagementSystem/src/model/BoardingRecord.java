package model;

public class BoardingRecord {

    // Defines basic variables
    private int passengerId;
    private String flightNumber;
    private long boardingTime;

    // Constructor Method
    public BoardingRecord(int passengerId, String flightNumber, long boardingTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.boardingTime = boardingTime;
    }

    // Getter Methods
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getBoardingTime() {
        return boardingTime;
    }

    // Prints boarding record details
    @Override
    public String toString() {
        return String.format("%-5d | %-8s | Time: %d", passengerId, flightNumber, boardingTime);
    }
}