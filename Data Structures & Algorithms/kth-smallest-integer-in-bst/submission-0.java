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
    PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

    public int kthSmallest(TreeNode root, int k) {
        trv(root, k);
        return pq.peek();
    }

    private void trv(TreeNode node, int k) {
        if (node == null) {
            return;
        }

        trv(node.left, k);

        pq.add(node.val);
        if (pq.size() > k) {
            pq.remove();
        }

        trv(node.right, k);
    }
}
