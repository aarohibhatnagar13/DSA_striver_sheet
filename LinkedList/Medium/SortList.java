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
    
    public ListNode sortList(ListNode head) {
        //merge Sort
        if(head==null ||head.next==null) return head;

        ListNode mid=middle(head);
        ListNode right=mid.next;// right head
        mid.next=null;// breaks LL into 2 LLs
        ListNode left=head; // left head

        left=sortList(left);
        right=sortList(right);
        return merge(left,right);

    }

    public static ListNode middle(ListNode head)
    {
        if(head==null ||head.next==null) return null;
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null) 
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        return slow;

    }

    public static ListNode merge(ListNode left,ListNode right)
    {
    
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        while(left!=null && right!=null)
        {
            if(left.val<right.val)
            {
                temp.next=left;
                temp=left;
                left=left.next;
            }
            else
            {
                temp.next=right;
                temp=right;
                right=right.next;
            }
        }
        if(left!=null) temp.next=left;
        else temp.next=right;
        
        return dummy.next;
    }
}
