class Solution {
    public ListNode removeDuplicates(ListNode head) {
        // Base case: empty list or single element list
        if (head == null || head.next == null) {
            return head;
        }
        
        ListNode curr = head;
        
        while (curr != null && curr.next != null) {
            // If the current value matches the next value, we found a duplicate
            if (curr.val == curr.next.val) {
                // Track the node after the duplicate(s)
                ListNode nextNode = curr.next.next;
                
                // Link current node to the node after the duplicate
                curr.next = nextNode;
                
                // If it wasn't the tail node, fix the backward (prev) pointer
                if (nextNode != null) {
                    nextNode.prev = curr;
                }
                // Note: We do NOT move 'curr' forward here because the 
                // new 'curr.next' might also be a duplicate!
            } else {
                // No duplicate found, safe to move forward
                curr = curr.next;
            }
        }
        
        return head;
    }
}