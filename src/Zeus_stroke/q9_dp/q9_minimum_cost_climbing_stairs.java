package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q9_minimum_cost_climbing_stairs {
    class Solution0 {
        public int minCostClimbingStairs(int[] cost) {
            int s=0;
            for(int i:cost)s+=i;
            int[][] dp=new int[cost.length + 1][s+1];
            for(int i=0; i<=cost.length; i++) Arrays.fill(dp[i], -1);
            return Math.min(helper(0,0, cost, dp), helper(1, 0, cost, dp));
        }
        int helper(int i, int c, int[] cost, int[][] dp){
            if(i>=cost.length)return c;
            if(dp[i][c]!=-1)return dp[i][c];
            return dp[i][c]=Math.min(helper(i+1, c+cost[i], cost, dp), helper(i+2, c+cost[i], cost, dp));
        }
    }
    class Solution {
        public int minCostClimbingStairs(int[] cost) {
            int[] dp=new int[cost.length + 1];
            Arrays.fill(dp, -1);
            return Math.min(helper(0, cost, dp), helper(1,  cost, dp));
        }
        int helper(int i, int[] cost, int[] dp){
            if(i>=cost.length)return 0;
            if(dp[i]!=-1)return dp[i];
            return dp[i]=cost[i] + Math.min(helper(i+1,  cost, dp), helper(i+2, cost, dp));
        }
    }
}
