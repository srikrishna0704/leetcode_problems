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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root==null && subRoot==null)return true;
        if(root==null || subRoot==null)return false;
        TreeNode cur=root;
        Stack<TreeNode> st=new Stack<>();
        while(cur!=null || !st.empty()){
            if((cur!=null && subRoot!=null) && (cur.val==subRoot.val)){
                if(isSame(cur,subRoot))return true;
            }
            if(cur!=null){
                st.push(cur);
                cur=cur.left;
            }
            else{
                cur=st.pop();
                cur=cur.right;
            }
        }
        return false;
    }
    public boolean isSame(TreeNode t1,TreeNode t2){
        if(t1==null && t2==null)return true;
        if(t1==null || t2==null)return false;
        if(t1.val!=t2.val)return false;
        return (isSame(t1.left,t2.left)&& isSame(t1.right,t2.right));
    }
}