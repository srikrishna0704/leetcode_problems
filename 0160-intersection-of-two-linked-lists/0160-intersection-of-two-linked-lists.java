/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
        ListNode t1=head1;
        ListNode t2=head2;
        while(t1!=t2){
            t1=(t1!=null)?t1.next:head2;
            t2=(t2!=null)?t2.next:head1;
        }
        return t1;
    }
}