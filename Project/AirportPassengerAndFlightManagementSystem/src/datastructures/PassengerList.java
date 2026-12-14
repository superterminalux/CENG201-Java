package datastructures;

import model.Passenger;

public class PassengerList {

    // Defines Node class for singly linked list
    private class Node {
        Passenger data;
        Node next;

        Node(Passenger data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public PassengerList() {
        head = null;
    }

    // Adds a new passenger to end of to the list
    public void addPassenger(Passenger p) {
        Node newNode = new Node(p);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Deletes a passenger according to ID and returns true if it's deleted
    public boolean removePassenger(int id) {
        if (head == null) {
            return false;
        }

        // Checks that if the passenger's id is the first node
        if (head.data.getPassengerId() == id) {
            head = head.next;
            return true;
        }

        Node prev = head;
        Node current = head.next;

        while (current != null) {
            if (current.data.getPassengerId() == id) {
                prev.next = current.next;
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false;
    }

    public Passenger findPassenger(int id) {
        Node current = head;

        while (current != null) {
            if (current.data.getPassengerId() == id) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // Prints all current passengers in the list
    public void printList() {
        if (head == null) {
            System.out.println("Passenger list is empty.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
