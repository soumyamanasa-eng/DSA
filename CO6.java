import java.util.*;

public class SubsetSumDP {

    public static void main(String[] args) {

        int[] deductions = {50000, 30000, 15000, 5000, 10000, 20000, 25000};
        int target = 100000;
        int n = deductions.length;

        boolean[][] dp = new boolean[n + 1][target + 1];

        for (int i = 0; i <= n; i++)
            dp[i][0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {

                if (deductions[i - 1] <= j)
                    dp[i][j] = dp[i - 1][j] ||
                               dp[i - 1][j - deductions[i - 1]];
                else
                    dp[i][j] = dp[i - 1][j];
            }
        }

        if (dp[n][target]) {
            System.out.println("Subset with sum " + target + " exists.");

            List<Integer> subset = new ArrayList<>();
            int i = n, j = target;

            while (i > 0 && j > 0) {
                if (dp[i - 1][j]) {
                    i--;
                } else {
                    subset.add(deductions[i - 1]);
                    j -= deductions[i - 1];
                    i--;
                }
            }

            System.out.println("Selected deductions:");
            for (int x : subset)
                System.out.print("₹" + x + " ");
        } else {
            System.out.println("No subset found.");
        }
    }
}