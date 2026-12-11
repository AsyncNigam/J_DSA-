package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q5_target_sum {
    class Solution {
        public int findTargetSumWays(int[] nums, int target) {
            int sum=0;
            for(int ele: nums)sum+=ele;
            int n=nums.length;
            int[][] dp=new int[n+1][2*sum+1];
            for(int i=0; i<=n; i++){
                Arrays.fill(dp[i], -1);
            }
            return ways(0, nums, target, sum, dp);
        }
        int ways(int i, int[] nums, int target, int sum, int[][]dp){
            if(i==nums.length){
                if(target==0)return 1;
                return 0;
            }
            if (Math.abs(target) > sum) return 0;
            if(dp[i][target+sum]!=-1)return dp[i][target+sum];
            int add=ways(i+1, nums, target-nums[i], sum, dp);
            int sub=ways(i+1, nums, target+nums[i], sum, dp);
            return dp[i][target+sum]=add+sub;
        }
    }
}
