/*Definition of doubly linked list:
class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode() {
        val = 0;
        next = null;
        prev = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        prev = null;
    }

    ListNode(int data1, ListNode next1, ListNode prev1) {
        val = data1;
        next = next1;
        prev = prev1;
    }
}
 */

class Solution {
    public ListNode deleteAllOccurrences(ListNode head, int target) {
    ListNode curr=head;
    if (head == null) {
            return null;
        }

        if (head.next == null) {
            if (head.val == target) {
                return null; // The only node matches, so delete it
            }
            return head; // The only node doesn't match, keep it
        }
    while(curr!=null)
    {
        if(curr.val==target)
        {
            if(curr==head)
            {
                head=curr.next;
                head.prev=null;
                curr=head;
            }
            else if(curr.next==null)
            {
                ListNode q=curr.prev;
                q.next=null;
            }
            else
            {
                ListNode q=curr.prev;
                ListNode s=curr.next;
                q.next=s;
                s.prev=q;
            }
        }
        curr=curr.next;
    }
    return head;
    }
}
