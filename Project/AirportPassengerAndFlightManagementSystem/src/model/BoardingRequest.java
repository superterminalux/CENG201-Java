package model;

public class BoardingRequest {

    // Defines basic variables
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    // Constructor Method
    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Getter Methods

    public int getPassengerId() {
        return  passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Prints boarding request details
    @Override
    public String toString() {
        return String.format("%-5d | %-8s | Time: %d", passengerId, flightNumber, requestTime);
    }

}