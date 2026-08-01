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
    int pridx = 0;
    Map<Integer,Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i =0; i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return build(preorder,0,inorder.length-1);
        
    }
    private TreeNode build(int[] preorder, int st,int end){
        if( st > end) return null;

        TreeNode node = new TreeNode(preorder[pridx++]);
        int idx=map.get(node.val);

        node.left = build(preorder,st,idx-1);
        node.right=build(preorder,idx+1,end);
        return node;
    }
}
