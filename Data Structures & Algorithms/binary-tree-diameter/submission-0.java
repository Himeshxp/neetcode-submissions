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
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        trv(root);
        return diameter;
    }

    private int trv(TreeNode node) {
        if (node == null) return 0;

        int left = trv(node.left);
        int right = trv(node.right);

        // Update the maximum diameter found so far
        diameter = Math.max(diameter, left + right);

        // Return the height of the current node
        return 1 + Math.max(left, right);
    }
}
