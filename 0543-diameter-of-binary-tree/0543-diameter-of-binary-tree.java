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
    private int diameterMax=0;
    public int diameterOfBinaryTree(TreeNode root) {
        calculateHeight(root);
        return diameterMax;
    }
    public int calculateHeight(TreeNode root){
        if(root==null)return 0;
        int lh=calculateHeight(root.left);
        int rh=calculateHeight(root.right);
        diameterMax=Math.max(diameterMax,lh+rh);
        return 1+Math.max(lh,rh);
    }
}