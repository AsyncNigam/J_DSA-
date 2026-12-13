package Zeus_stroke.q9_dp;

import java.util.Arrays;

public class q6_lcs {
    class Solution {
        public int longestCommonSubsequence(String text1, String text2) {
            int i=text1.length()-1;
            int j=text2.length()-1;
            int[][] dp=new int[i+2][j+2];
            for(int k=0;k<=i+1;k++){
                Arrays.fill(dp[k], -1);
            }
            return lcs(i, text1, j, text2, dp);
        }
        int lcs(int i, String text1, int j, String text2, int[][] dp){
            if(i<0 || j<0)return 0;
            if(dp[i][j]!=-1)return dp[i][j];
            if(text1.charAt(i)==text2.charAt(j))return  dp[i][j]=1+lcs(i-1, text1, j-1, text2, dp);
            else{
                return  dp[i][j]=Math.max(lcs(i, text1, j-1, text2, dp), lcs(i-1, text1, j, text2, dp));
            }

        }
    }
}
