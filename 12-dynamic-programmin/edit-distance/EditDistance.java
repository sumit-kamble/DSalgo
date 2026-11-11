import java.util.Arrays;

public class EditDistance {

    private static int solve(String word1, String word2, int i, int j, int[][] dp) {
        if (i < 0) {
            return j + 1;
        }

        if (j < 0) {
            return i + 1;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (word1.charAt(i) == word2.charAt(j)) {
            return dp[i][j] = solve(word1, word2, i - 1, j - 1, dp);
        }

        int insert = solve(word1, word2, i, j - 1, dp);
        int delete = solve(word1, word2, i - 1, j, dp);
        int replace = solve(word1, word2, i - 1, j - 1, dp);

        return dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));

    }

    public static int minDistanceMemo(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(word1, word2, m - 1, n - 1, dp);
    }

    public static int minDistanceTabulation(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[i][j] = minimum operations required to convert word1[0..i-1] to
        // word2[0..j-1]
        int[][] dp = new int[m + 1][n + 1];

        // base cases
        // word1 -> empty string
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i; // delete all characters from word1
        }

        // empty string -> word2
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j; // insert all characters of word2
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // no operation needed
                } else {
                    int insert = dp[i][j - 1];
                    int delete = dp[i - 1][j];
                    int replace = dp[i - 1][j - 1];

                    dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        String str1 = "kitten";
        String str2 = "sitting";
        int distance1 = minDistanceMemo(str1, str2);
        int distance2 = minDistanceTabulation(str1, str2);
        System.out.println("Edit distance between \"" + str1 + "\" and \"" + str2 + "\": " + distance1);
        System.out.println("Edit distance between \"" + str1 + "\" and \"" + str2 + "\": " + distance2);
    }
}
