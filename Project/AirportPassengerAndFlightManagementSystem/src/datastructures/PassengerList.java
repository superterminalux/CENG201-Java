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

    // Adds the sorting algorithm statements for mergeSort
    public void sortByTicketClasses() {
        head = mergeSort(head);
    }

    private Node mergeSort(Node start) {
        if (start == null || start.next == null) {
            return start;
        }

        Node middle = getMiddle(start);
        Node rightSide = middle.next;
        middle.next = null;

        Node leftPointer = mergeSort(start);
        Node rightPointer = mergeSort(rightSide);

        return mergeSort(leftPointer, rightPointer);
    }

    private Node getMiddle(Node start) {
        Node slow = start;
        Node fast = start.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    private int classRank(String ticketClass) {
        if (ticketClass == null) {
            return 99;
        }

        String aValue = ticketClass.trim();
        if (aValue.equalsIgnoreCase("First")) {
            return 1;
        } else if (aValue.equalsIgnoreCase("Business")) {
            return 2;
        } else if (aValue.equalsIgnoreCase("Economy")) {
            return 3;
        }

        return 99;
    }

    private Node mergeSort(Node leftPointer, Node rightPointer) {
        if (leftPointer == null) {
            return rightPointer;
        }
        if (rightPointer == null) {
            return leftPointer;
        }

        Node resultHead;
        Node tail;

        int leftRank = classRank(leftPointer.data.getTicketClass());
        int rightRank = classRank(rightPointer.data.getTicketClass());

        if (leftRank <= rightRank) {
            resultHead = leftPointer;
            leftPointer = leftPointer.next;
        } else {
            resultHead = rightPointer;
            rightPointer = rightPointer.next;
        }
        tail = resultHead;

        while (leftPointer != null && rightPointer != null) {
            rightRank = classRank(rightPointer.data.getTicketClass());
            leftRank = classRank(leftPointer.data.getTicketClass());

            if (leftRank <= rightRank) {
                tail.next = leftPointer;
                leftPointer = leftPointer.next;
            } else {
                tail.next = rightPointer;
                rightPointer = rightPointer.next;
            }

            tail = tail.next;
        }

        if (leftPointer != null) {
            tail.next = leftPointer;
        } else {
            tail.next = rightPointer;
        }

        return resultHead;
    }

    /**

    Recursive Function, but it's not suitable for large inputs because of StackOverFlowError

      private Node mergeSort(Node leftPointer, Node rightPointer) {

        if (rightPointer == null) {
            return leftPointer;
        }

        if (leftPointer == null) {
            return rightPointer;
        }

        int rightRank = classRank(rightPointer.data.getTicketClass());
        int leftRank = classRank(leftPointer.data.getTicketClass());

        Node result;
        if (leftRank <= rightRank) {
            result = leftPointer;
            result.next = mergeSort(leftPointer.next, rightPointer);
        } else {
            result = rightPointer;
            result.next = mergeSort(leftPointer, rightPointer.next);
        }

        return result;
    }
     **/
}
