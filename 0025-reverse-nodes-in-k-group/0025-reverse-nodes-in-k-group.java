/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<ListNode> st=new Stack<>();
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode prev=dummy;
        ListNode cur=head;
        while(cur!=null){
            int count=0;
            while(cur!=null && count<k){
                st.push(cur);
                cur=cur.next;
                count++;
            }
            if(st.size()==k){
                while(!st.empty()){
                prev.next=st.pop();
                prev=prev.next;
                }
                prev.next=cur;
            }
        }
        return dummy.next;
    }
}