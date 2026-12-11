/**
 * BalancedBrackets.java
 * Checks whether brackets in a given expression are balanced.
 *
 * Your Name:        _________________
 * Your Student ID:  240446034
 * Your Date:        26.10.26
 */

package Exercise_1;

public class BalancedBrackets {

    public static boolean isBalanced(String s) {
        // Create a stack to store opening brackets
        BracketStack stack = new BracketStack();

        // Traverse the string character by character
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            // If the character is an opening bracket, push it onto the stack
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            }
            // If it is a closing bracket, check for a matching opening bracket
            else if (current == ')' || current == ']' || current == '}') {
                // If stack is empty, there is no matching opening bracket
                if (stack.isEmpty()) {
                    return false;
                }

                char topChar = stack.pop();
                if (!isMatchingPair(topChar, current)) {
                    return false;
                }
            }
            // Other characters (letters, digits, etc.) are ignored
        }

        // If the stack is empty at the end, all brackets were properly closed
        return stack.isEmpty();
    }

    // Helper method to check if opening and closing brackets match
    private static boolean isMatchingPair(char opening, char closing) {
        if (opening == '(' && closing == ')') {
            return true;
        }
        if (opening == '[' && closing == ']') {
            return true;
        }
        if (opening == '{' && closing == '}') {
            return true;
        }
        return false;
    }
}