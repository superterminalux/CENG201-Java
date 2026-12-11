/**
 * PalindromeDemo.java
 * Checks whether a user-entered string is a palindrome using a Stack and a Queue.
 *
 * Your Name:        __________________
 * Your Student ID:  240446034
 * Your Date:        16.11.26
 */

package Exercise_3;

import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user to enter a string
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        // Create a Stack and a Queue with capacity equal to the string length
        Stack stack = new Stack(text.length());
        Queue queue = new Queue(text.length());

        // Insert each character into both the stack and the queue
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }

        // Compare characters removed from the stack (LIFO) and queue (FIFO)
        boolean isPalindrome = true;

        while (!queue.isEmpty()) {
            char stackChar = stack.pop();
            char queueChar = queue.dequeue();

            if (stackChar != queueChar) {
                isPalindrome = false;
                break;
            }
        }

        // Display the result
        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text + "\" is not a palindrome.");
        }

        input.close();
    }
}