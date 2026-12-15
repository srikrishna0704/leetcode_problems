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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> li=new ArrayList<>();
        if(root==null)return li;
        Stack<TreeNode> st=new Stack<>();
        Stack<TreeNode> st2=new Stack<>();
        TreeNode cur=root;
        while(cur!=null || !st.empty()){
            if(cur!=null){
                st.push(cur);
                cur=cur.left;
            }
            else{
                TreeNode top=st.peek();
                if(st2.empty() || st2.peek()!=top){
                    st2.push(top);
                    cur=top.right;
                }
                else{
                    st.pop();
                    st2.pop();
                    li.add(top.val);
                }
            }

        }
        return li;
    }
}