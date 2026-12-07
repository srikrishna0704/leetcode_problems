/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node cur=head;
        while(cur!=null){
            if(cur.child!=null){
                Node curNext=cur.next;
                cur.next=flatten(cur.child);
                cur.next.prev=cur;
                cur.child=null;
                Node last=cur.next;
                while(last.next!=null){
                    last=last.next;
                }
                if(curNext!=null){
                    last.next=curNext;
                    curNext.prev=last;
                }
            }
            cur=cur.next;
        }
        return head;
    }
}