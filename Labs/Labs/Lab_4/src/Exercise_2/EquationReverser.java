/**
 * EquationReverser.java
 * Reverses a mathematical equation while keeping multi-digit numbers intact.
 *
 * Your Name:        _________________
 * Your Student ID:  240446034
 * Your Date:        26.10.26
 */

package Exercise_2;

public class EquationReverser {

    // Static so it can be called directly via EquationReverser.reverseEquation(...) without creating an object
    public static String reverseEquation(String equation) {
        TokenStack stack = new TokenStack();

        int i = 0;

        // Traverse the equation from left to right
        while (i < equation.length()) {
            char current = equation.charAt(i);

            // If the current character is a digit, read the entire number as one token
            if (Character.isDigit(current)) {
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                stack.push(equation.substring(start, i));
            } else {
                // Otherwise, push the operator as a single-character String
                stack.push(String.valueOf(current));
                i++;
            }
        }

        // Pop all tokens from the stack to build the reversed equation
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }
}