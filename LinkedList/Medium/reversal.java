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
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null)
        return head;
        if(head.next.next==null)
        {
            ListNode p=head.next;
            p.next=head;
            head.next=null;
            head=p;
            return head;
        }

        // now for more than 2 nodes;
        ListNode current=head;
        ListNode forward1=head.next;
        ListNode forward2=head.next.next;
        while(forward2!=null)
        {
            if(current==head)
            current.next=null;

            forward1.next=current;
            current=forward1;
            forward1=forward2;
            forward2=forward2.next;
        }

        forward1.next=current;
        head=forward1;
        return head;
        
    }
}



        
