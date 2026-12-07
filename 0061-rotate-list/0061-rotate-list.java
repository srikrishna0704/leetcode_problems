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
    public ListNode rotateRight(ListNode head, int k) {
        int cnt=1;
        ListNode temp=head;
        if(head==null) return null;
        while(temp.next!=null){
            temp=temp.next;
            cnt++;
        }
        k=k%cnt;
        if(k==0)return head;
        temp.next=head;
        int rem=cnt-k-1;
        ListNode t1=head;
        while(rem>0){
            rem--;
            t1=t1.next;
        }
        head=t1.next;
        t1.next=null;
        return head;
    }
}