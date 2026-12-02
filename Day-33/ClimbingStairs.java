// ----------------------DP--------------------
// 1. Memoization - Recursion + storing
// (Start with big problem then small and small)

// 2. Tabulation - Iteration + storing
// (Start with the small problem then find bigger ones)



// import java.util.*;

// public class ClimbingStairs {
//     public static int solve(int n, int[] dp){
//         if(n <= 2){
//             return n;
//         }

//         if(dp[n] != -1){
//             return dp[n];
//         }

//         dp[n] = solve(n-1, dp) + solve(n-2, dp);

//         return dp[n];
//     }

//     public static void main(String[] args) {
//         int n=4;

//         int[] dp = new int[n+1];
//         Arrays.fill(dp, -1);

//         System.out.println(solve(n, dp));
//     }
// }




// ------------Memoization-------------


public class ClimbingStairs {

    public static void main(String[] args) {
        int n=4;

        if(n <= 2){
            System.out.println(n);
            return;
        }

        int[] dp = new int[n+1];

        dp[1] = 1;
        dp[2] = 2;

        for(int i=3; i<=n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        System.out.println(dp[n]);
    }
}