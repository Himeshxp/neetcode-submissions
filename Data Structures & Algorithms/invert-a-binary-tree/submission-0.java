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
    public TreeNode invertTree(TreeNode root) {
        // node.right.right = node.left.left;
        // node.left.right = node.right.left
        // node.left = node.right thwn return;

        return trv(root);
    }
    private TreeNode trv(TreeNode node) {
        if (node == null) {
            return null;
        }
        TreeNode leftnode = trv(node.left);
        TreeNode rightnode = trv(node.right);

        node.right=leftnode;
        node.left=rightnode;

        return node;
    }
}
