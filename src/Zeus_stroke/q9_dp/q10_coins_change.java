package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q10_coins_change {
    class Solution {
        public int coinChange(int[] coins, int amount) {
            int[][] dp = new int[coins.length][amount + 1];
            for (int i = 0; i < coins.length; i++) {
                Arrays.fill(dp[i], -2);
            }
            return helper(0, coins, amount, dp);
        }

        int helper(int i, int[] coins, int amount, int[][] dp) {
            if (amount == 0) return 0;
            if (amount < 0 || i >= coins.length) return -1;
            if (dp[i][amount] != -2) return dp[i][amount];

            int skip = helper(i + 1, coins, amount, dp);
            int take = -1;
            if (coins[i] <= amount) {
                int res = helper(i, coins, amount - coins[i], dp);
                if (res != -1) take = 1 + res;
            }

            if (take == -1) return dp[i][amount] = skip;
            if (skip == -1) return dp[i][amount] = take;
            return dp[i][amount] = Math.min(take, skip);
        }
    }
}
