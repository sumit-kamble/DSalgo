
class Solution {

    /**
     * Determines whether a parenthesis string is valid.
     *
     * Characters:
     * '(' -> Opening parenthesis
     * ')' -> Closing parenthesis
     * '*' -> Can represent '(', ')' or an empty string.
     *
     * Approach: Greedy
     *
     * Maintain two variables:
     * minOpen -> Minimum possible unmatched opening parentheses.
     * maxOpen -> Maximum possible unmatched opening parentheses.
     *
     * Instead of deciding what '*' represents immediately,
     * maintain the range of all possible balances.
     *
     * @param s Input string containing '(', ')' and '*'.
     * @return true if the string can be made valid, otherwise false.
     *
     *         Time Complexity: O(n)
     *         Space Complexity: O(1)
     */
    public boolean checkValidString(String s) {

        // Minimum and maximum possible unmatched
        // opening parentheses at the current position.
        int minOpen = 0;
        int maxOpen = 0;

        // Process each character exactly once.
        for (char ch : s.toCharArray()) {

            // Case 1: Opening parenthesis.
            // Both minimum and maximum balances increase.
            if (ch == '(') {

                minOpen++;
                maxOpen++;

            }

            // Case 2: Closing parenthesis.
            // Both minimum and maximum balances decrease.
            else if (ch == ')') {

                minOpen--;
                maxOpen--;

            }

            // Case 3: Wildcard '*'.
            // It can represent:
            // '(' -> Increase balance.
            // ')' -> Decrease balance.
            // '' -> Keep balance unchanged.
            else {

                minOpen--;
                maxOpen++;
            }

            // A negative minimum balance is not possible.
            // Treat the minimum possible balance as zero.
            minOpen = Math.max(minOpen, 0);

            // If maximum balance becomes negative,
            // even the most optimistic interpretation
            // cannot make this prefix valid.
            if (maxOpen < 0) {
                return false;
            }
        }

        // If minimum possible balance is zero,
        // at least one valid interpretation exists.
        return minOpen == 0;
    }

    /**
     * Local test cases to verify the implementation.
     */
    public static void main(String[] args) {

        Solution solution = new Solution();

        String[] testCases = {
                "()",
                "(*)",
                "(*))",
                "(*",
                "(((*)",
                "())*",
                "((()))",
                "(*()",
                "****",
                ""
        };

        for (String input : testCases) {

            System.out.println(
                    "Input: " + input +
                            " | Output: " +
                            solution.checkValidString(input));
        }
    }
}
