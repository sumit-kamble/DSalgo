
import java.util.ArrayList;
import java.util.List;

class Solution {

    /**
     * Generates all combinations of well-formed parentheses
     * containing n pairs of parentheses.
     *
     * Approach: Backtracking
     *
     * Rules:
     * 1. Add '(' only when open < n.
     * 2. Add ')' only when close < open.
     * 3. When the current string reaches length 2 * n,
     * add it to the result.
     *
     * @param n Number of pairs of parentheses.
     * @return List containing all valid combinations.
     *
     *         Time Complexity: O(Cn * n)
     *         Space Complexity: O(n) auxiliary space,
     *         excluding the output list.
     *
     *         Cn represents the nth Catalan number.
     */
    public List<String> generateParenthesis(int n) {

        // Stores all valid parenthesis combinations.
        List<String> result = new ArrayList<>();

        // StringBuilder maintains the current combination.
        StringBuilder current = new StringBuilder();

        // Start backtracking with zero opening
        // and zero closing parentheses.
        backtrack(n, 0, 0, current, result);

        return result;
    }

    /**
     * Recursively constructs valid parenthesis combinations.
     *
     * @param n       Total number of pairs required.
     * @param open    Number of opening parentheses used.
     * @param close   Number of closing parentheses used.
     * @param current Current combination being constructed.
     * @param result  Stores all valid combinations.
     */
    private void backtrack(
            int n,
            int open,
            int close,
            StringBuilder current,
            List<String> result) {

        // Base case:
        // A complete combination contains exactly 2 * n characters.
        if (current.length() == 2 * n) {

            // Store the completed valid combination.
            result.add(current.toString());

            return;
        }

        // Choice 1: Add an opening parenthesis.
        // We cannot use more than n opening parentheses.
        if (open < n) {

            // Make the choice.
            current.append('(');

            // Explore the next recursive state.
            backtrack(n, open + 1, close, current, result);

            // Backtrack:
            // Remove the last character to explore other possibilities.
            current.deleteCharAt(current.length() - 1);
        }

        // Choice 2: Add a closing parenthesis.
        // A closing parenthesis can only be added
        // when there is an unmatched opening parenthesis.
        if (close < open) {

            // Make the choice.
            current.append(')');

            // Explore the next recursive state.
            backtrack(n, open, close + 1, current, result);

            // Backtrack:
            // Remove the last character to explore other possibilities.
            current.deleteCharAt(current.length() - 1);
        }
    }

    /**
     * Local test cases.
     */
    public static void main(String[] args) {

        Solution solution = new Solution();

        // Test with different values of n.
        for (int n = 1; n <= 4; n++) {

            List<String> result = solution.generateParenthesis(n);

            System.out.println("n = " + n);
            System.out.println("Output: " + result);
            System.out.println("Total combinations: " + result.size());
            System.out.println();
        }
    }
}
