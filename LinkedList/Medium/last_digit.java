class Solution {

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev; // prev will be the new head
    }

    public ListNode addOne(ListNode head) {
        // 1. Reverse the list so we can add from the least significant digit
        head = reverse(head);
        
        ListNode curr = head;
        ListNode tail = null; // Track the last node to easily append a final carry if needed
        int carry = 1;        // Start with a carry of 1 (representing the "+1")

        // 2. Loop through and update values
        while (curr != null) {
            int sum = curr.val + carry;
            curr.val = sum % 10;
            carry = sum / 10;
            
            tail = curr;       // Keep track of the last node
            curr = curr.next;  // Crucial: Move to the next node
        }

        // 3. If there is still a carry left over (e.g., 999 + 1 = 1000)
        if (carry > 0) {
            tail.next = new ListNode(carry);
        }

        // 4. Reverse the list back to its original order
        return reverse(head);
    }
}