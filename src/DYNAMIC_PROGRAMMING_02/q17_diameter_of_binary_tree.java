package DYNAMIC_PROGRAMMING_02;

import Binary_Search_Tree.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class q17_diameter_of_binary_tree {

    class Solution {
        public int levels(TreeNode root, Map<TreeNode,Integer> dp) {
            if(root==null) return 0;
            if(dp.containsKey(root)) return dp.get(root);
            int leftLevels = levels(root.left,dp);
            int rightLevels = levels(root.right,dp);
            dp.put(root,1 + Math.max(leftLevels,rightLevels));
            return dp.get(root);
        }
        public int diameter(TreeNode root, Map<TreeNode,Integer> dp) {
            if(root==null) return 0;
            int myDia = levels(root.left,dp) + levels(root.right,dp);
            int leftDia = diameter(root.left,dp);
            int rightDia = diameter(root.right,dp);
            return Math.max(myDia,Math.max(leftDia,rightDia));
        }
        public int diameterOfBinaryTree(TreeNode root) {
            Map<TreeNode,Integer> dp = new HashMap<>();
            return diameter(root,dp);
        }
    }
}
