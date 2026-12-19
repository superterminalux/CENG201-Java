package model;

public class BoardingRecord {

    // Defines basic variables
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    // Constructor Method
    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = getRequestTime();
    }

    // Getter Methods
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Prints boarding record details
    @Override
    public String toString() {
        return String.format("%-5d | %-8s | Time: %d", passengerId, flightNumber, requestTime);
    }
}