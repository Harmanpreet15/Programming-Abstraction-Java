// -----------MEMOIZATION--------------


// import java.util.*;

// public class LeetCode198 {
//     public static int solve(int n, int[] nums, int[] dp){
//         if(n == 0){
//             return nums[0];
//         }

//         if(n < 0){
//             return 0;
//         }

//         if(dp[n] != -1){
//             return dp[n];
//         }

//         dp[n] = Math.max(solve(n-1, nums, dp), solve(n-2, nums, dp) + nums[n]);

//         return dp[n];
//     }

//     public static void main(String[] args) {
//         int[] nums = {2, 7, 9, 3, 1};
//         int n = nums.length;
//         int[] dp = new int[n];

//         Arrays.fill(dp, -1);

//         System.out.println(solve(n-1, nums, dp));
//     }    
// }



// -----------TABULATION------------

public class LeetCode198 {
    public static void main(String[] args) {
        int[] nums = {2, 7, 9, 3, 1};
        int n = nums.length;

        if(n == 1){
            System.out.println(nums[0]);
            return;
        }

        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for(int i=2; i<n; i++){
            dp[i] = Math.max(nums[i] + dp[i-2], dp[i-1]);
        }

        System.out.println(dp[n-1]);
    }    
}
