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
        if(head==null || head.next==null)
        {
        return head;
        }
        // to get to know length
        ListNode curr=head;
        int counter=0;
        //calculate length of list and tail
        while(curr.next!=null)
        {
            curr=curr.next;
            ++counter;
        }
        ++counter;//for length
        k=k%counter;
        if(k==0) return head;

        //try to get the head & tail .. tail se ek pehle head hogi
       curr.next=head; // poora jud gaya 
       curr=head;
       int num=counter-k-1;// 
       while(num!=0)
       {
         curr=curr.next;
         --num;
       }
       ListNode head2=curr.next;
       curr.next=null;
       
       return head2;
}
}