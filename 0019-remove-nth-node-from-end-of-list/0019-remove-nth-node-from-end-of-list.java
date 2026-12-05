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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=findCount(head);
        if(head==null || head.next==null){
            if(n==1){
                return null;
            }
            return head;
        }
        int pos=count-n+1;
        if(pos==1){
            return head.next;
        }
        ListNode temp=head;
        ListNode prev=null;
        int c=1;
        while(temp !=null){
            if(c==pos){
                prev.next=temp.next;
                break;
            }
            c++;
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
    public int findCount(ListNode head){
        ListNode temp=head;
        int count=1;
        while(temp.next!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
}