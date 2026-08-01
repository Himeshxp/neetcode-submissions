/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxDepth(TreeNode root) {
        return trv(root);
        
    }
    private int trv(TreeNode node){
        if(node == null) return 0;

        int left = 1 + trv(node.left);
        int right = 1 + trv(node.right);
        return (int)Math.max(left,right);
    }
}
