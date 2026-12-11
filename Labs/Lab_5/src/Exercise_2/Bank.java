/**
 * Bank.java
 * Manages three bank tellers and a waiting queue for customers.
 *
 * Your Name:        _________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_2;

public class Bank {

    private String[] tellers;   // null means the teller is available
    private Queue waitingQueue; // Holds customers when all tellers are busy

    public Bank() {
        tellers = new String[3];
        for (int i = 0; i < tellers.length; i++) {
            tellers[i] = null;
        }
        waitingQueue = new Queue();
    }

    // Handles a new customer arriving at the bank
    public void arrive(String customerName) {
        System.out.println("Customer " + customerName + " arrived.");

        // Look for the first available teller
        for (int i = 0; i < tellers.length; i++) {
            if (tellers[i] == null) {
                tellers[i] = customerName;
                System.out.println(customerName + " is assigned to Teller " + (i + 1) + ".");
                System.out.println();
                return;
            }
        }

        // If all tellers are busy, add the customer to the waiting queue
        System.out.println("All tellers are busy.");
        waitingQueue.enqueue(customerName);
        System.out.println(customerName + " joins the waiting queue.");
        System.out.println();
    }

    // Completes the transaction at the given teller and calls the next waiting customer
    public void completeTransaction(int tellerNumber) {
        if (tellerNumber < 1 || tellerNumber > 3) {
            System.out.println("Invalid teller number!");
            return;
        }

        int index = tellerNumber - 1;

        if (tellers[index] == null) {
            System.out.println("Teller " + tellerNumber + " is already available.");
            return;
        }

        System.out.println("Teller " + tellerNumber + " completed " + tellers[index] + "'s transaction.");
        tellers[index] = null;

        assignNextCustomer(tellerNumber);
        System.out.println();
    }

    // Assigns the front customer in the waiting queue to the available teller
    public void assignNextCustomer(int tellerNumber) {
        if (!waitingQueue.isEmpty()) {
            String nextCustomer = waitingQueue.dequeue();
            tellers[tellerNumber - 1] = nextCustomer;
            System.out.println(nextCustomer + " is assigned to Teller " + tellerNumber + ".");
        }
    }

    // Displays the current status of all tellers and the waiting queue
    public void displayStatus() {
        System.out.println("---------- BANK STATUS ----------");

        for (int i = 0; i < tellers.length; i++) {
            System.out.print("Teller " + (i + 1) + ": ");

            if (tellers[i] == null) {
                System.out.println("Available");
            } else {
                System.out.println(tellers[i]);
            }
        }

        System.out.print("Waiting Queue: ");
        waitingQueue.display();

        System.out.println("---------------------------------");
        System.out.println();
    }
}