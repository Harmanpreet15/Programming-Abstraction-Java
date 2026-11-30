// ----------------------DP--------------------
// 1. Memoization - Recursion + storing
// (Start with big problem then small and small)

// 2. Tabulation - Iteration + storing
// (Start with the small problem then find bigger ones)


import java.util.*;


public class ClimbingStairs {
    static int climbStairs(int n) {

        int[] dp = new int[n + 1];

        Arrays.fill(dp, -1);

        return solve(n, dp);
    }

    static int solve(int n, int[] dp) {

        // Base cases
        if (n == 0 || n == 1) {
            return 1;
        }

        // Already calculated?
        if (dp[n] != -1) {
            return dp[n];
        }

        // Calculate and store
        dp[n] = solve(n - 1, dp) + solve(n - 2, dp);

        return dp[n];
    }

    public static void main(String[] args) {
        int n=4;
        System.out.println(climbStairs(n));
    }
}