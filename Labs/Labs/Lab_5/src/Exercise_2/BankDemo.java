/**
 * BankDemo.java
 * Simulates customer arrivals and completed transactions at the bank.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_2;

public class BankDemo {

    public static void main(String[] args) {

        Bank bank = new Bank();

        // Simulate customer arrivals
        bank.arrive("Ali");
        bank.arrive("Ayse");
        bank.arrive("Mehmet");
        bank.arrive("Zeynep");
        bank.arrive("Can");

        // Display the current bank status
        bank.displayStatus();

        // Complete Teller 2's transaction
        bank.completeTransaction(2);
        bank.displayStatus();

        // Complete Teller 1's transaction
        bank.completeTransaction(1);
        bank.displayStatus();
    }
}