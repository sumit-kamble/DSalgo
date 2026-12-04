import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class Solution {

    /**
     * Determines whether a string containing brackets is valid.
     *
     * A string is valid if:
     * 1. Every opening bracket has a corresponding closing bracket.
     * 2. Brackets are closed in the correct order.
     * 3. Every closing bracket matches the most recently opened
     * unmatched bracket.
     *
     * Approach:
     * - Use a stack to track opening brackets.
     * - Push every opening bracket onto the stack.
     * - For every closing bracket, pop the most recent opening
     * bracket and check whether the types match.
     * - The string is valid only if the stack is empty at the end.
     *
     * @param s Input string containing brackets.
     * @return true if the string is valid, otherwise false.
     *
     *         Time Complexity: O(n)
     *         Space Complexity: O(n)
     */
    public boolean isValid(String s) {

        // Stack to store unmatched opening brackets.
        // ArrayDeque provides efficient stack operations.
        Deque<Character> stack = new ArrayDeque<>();

        // Map each closing bracket to its corresponding opening bracket.
        Map<Character, Character> bracketMap = new HashMap<>();

        bracketMap.put(')', '(');
        bracketMap.put('}', '{');
        bracketMap.put(']', '[');

        // Process every character in the input string.
        for (char ch : s.toCharArray()) {

            // Case 1: Opening bracket.
            // Push it onto the stack because it needs to be matched later.
            if (ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);

            } else {

                // Case 2: Closing bracket.
                // If the stack is empty, there is no opening bracket
                // available to match the current closing bracket.
                if (stack.isEmpty()) {
                    return false;
                }

                // Remove the most recently inserted opening bracket.
                char top = stack.pop();

                // Check whether the opening bracket matches
                // the current closing bracket.
                if (top != bracketMap.get(ch)) {
                    return false;
                }
            }
        }

        // If the stack is empty, all opening brackets were matched.
        // Otherwise, some opening brackets remain unmatched.
        return stack.isEmpty();
    }

    /**
     * Local test cases for understanding the implementation.
     */
    public static void main(String[] args) {

        Solution solution = new Solution();

        String[] testCases = {
                "()",
                "()[]{}",
                "(]",
                "([)]",
                "{[]}",
                "(",
                ")",
                "",
                "((()))"
        };

        for (String input : testCases) {

            System.out.println(
                    "Input: " + input +
                            " | Output: " + solution.isValid(input));
        }
    }
}
