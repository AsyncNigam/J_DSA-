package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q10_coins_change {
    class Solution {
        public int coinChange(int[] coins, int amount) {
            Arrays.sort(coins);
            return helper(0, 0, coins, amount);
        }
        int helper(int i,int count, int[] coins, int amount){
            if(i>=coins.length)return -1;
            if(amount==0)return count;
            int take=helper(i, count+1, coins, amount-coins[i]);
            int skip=helper(i+1, count, coins, amount);

            if(coins[i]>amount)return skip;
            return take;
        }
    }
}
