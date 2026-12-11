// -------------Coin change----------------
// It is a classic example of Unbounded Knapsack DP.

import java.util.Arrays;

public class LeetCode322 {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;
        for(int i=1; i<=amount; i++){
            for(int coin : coins){
                if(coin <= i){
                    dp[i] = Math.min(dp[i], dp[i-coin]+1);
                }
            }
        }

        if(dp[amount] == amount+1){
            return -1;
        }

        return dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1,2,5};
        int amount = 11;

        System.out.println(coinChange(coins, amount));
    }
}
