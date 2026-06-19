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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2){
         ListNode dummyNode = new ListNode(-1);
        ListNode curr = dummyNode;
        
        ListNode t1 = l1;
        ListNode t2 = l2;
        int carry = 0;

        // we are making a new LL nd then traversing 
        while (t1 != null || t2 != null || carry > 0) {
            int sum = carry;

            // Add value from the first list if it exists
            if (t1 != null) {
                sum += t1.val;
                t1 = t1.next;
            }

            // Add value from the second list if it exists
            if (t2 != null) {
                sum += t2.val;
                t2 = t2.next;
            }

            // Calculate new carry and the digit to store
            carry = sum / 10;
            ListNode newNode = new ListNode(sum % 10);

            // Connect the new node and move the current pointer
            curr.next = newNode;
            curr = curr.next;
        }
     
        // The actual result starts right after the dummy node
        return dummyNode.next;
    }
}

       

     