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
        if(head==null || k==1) return head;
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            ListNode kthNode=getkthNode(temp,k);
            if(kthNode==null){
                if(prev!=null){
                    prev.next=temp;
                }
                break;
            }
            ListNode next=kthNode.next;
            kthNode.next=null;
            reverseList(temp);
            if(head==temp){
                head=kthNode;
            }else{
                prev.next=kthNode;
            }
            prev=temp;
            temp=next;
        }
        return head;
    }
    public  ListNode getkthNode(ListNode temp,int k){
        k-=1;
        while(temp!=null && k>0){
            temp=temp.next;
            k--;
        }
        return temp;
    }
    public void reverseList(ListNode head){
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            ListNode next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
    }
}