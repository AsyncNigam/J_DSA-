package DYNAMIC_PROGRAMMING_02;

import Binary_Search_Tree.TreeNode;

public class q18_binary_tree_max_path_sum {
    class Solution {
        int max;
        public int maxPathSum(TreeNode root) {
            max=Integer.MIN_VALUE;
            lineSum(root);
            return max;
        }
        int lineSum(TreeNode root){
            if(root==null)return 0;
            int leftSum= lineSum(root.left);
            int rightSum= lineSum(root.right);
            int pathSum= root.val;
            if(leftSum>0)pathSum+=leftSum;
            if(rightSum>0)pathSum+=rightSum;
            max=Math.max(max, pathSum);
            return root.val+Math.max(0, Math.max(leftSum, rightSum));
        }
    }
}
