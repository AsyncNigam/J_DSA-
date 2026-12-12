package DYNAMIC_PROGRAMMING_02;

public class q16_unique_binary_search_trees_dp {
//    this is a question of 1d dp but here we are using nested loops
//Catalan number question example

//    time = O(n^2)
//    space= O(n)
    class Solution {
    public int numTrees(int n) {
        if(n<=1)return 1;
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<=n;i++){
            for(int j=1; j<=i; j++){
                dp[i]+=dp[j-1]*dp[i-j];
            }
        }
        return dp[n];
    }
}
}
