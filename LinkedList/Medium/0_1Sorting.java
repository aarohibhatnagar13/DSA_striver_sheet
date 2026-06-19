// Definition of singly linked list:
class ListNode {
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}

class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode start = null, mid = null, end = null;
        ListNode start_head = null, mid_head = null, end_head = null;

        ListNode curr = head;
        while (curr != null) {
            if (curr.data == 0) {
                if (start == null) {
                    start = curr;
                    start_head = start;
                } else {
                    start.next = curr;
                    start = curr;
                }
            } else if (curr.data == 1) {
                if (mid == null) {
                    mid = curr;
                    mid_head = mid;
                } else {
                    mid.next = curr;
                    mid = curr;
                }
            } else if (curr.data == 2) {
                if (end == null) {
                    end = curr;
                    end_head = end;
                } else {
                    end.next = curr;
                    end = curr;
                }
            }
            curr = curr.next;
        }

        // --- OPTIMIZED & FIXED LINKING LOGIC ---
        
        // Link start chain to the next available segment (mid_head or end_head)
        if (start != null) {
            start.next = (mid_head != null) ? mid_head : end_head;
        }
        
        // Link mid chain to end_head
        if (mid != null) {
            mid.next = end_head;
        }
        
        // Always terminate the last chain to prevent infinite circular links
        if (end != null) {
            end.next = null;
        }

        // Determine the correct head of the sorted list to return
        if (start_head != null) {
            return start_head;
        } else if (mid_head != null) {
            return mid_head;
        } else {
            return end_head;
        }
    }
}

public class Main {
    public static void printList(ListNode head) {
        ListNode temp = head;
        System.out.print("[");
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(", ");
            temp = temp.next;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        // Testing the fixed logic with previously failing edge cases
        System.out.print("Testing [2, 2, 1, 2]: ");
        ListNode case1 = new ListNode(2, new ListNode(2, new ListNode(1, new ListNode(2))));
        printList(sol.sortList(case1));

        System.out.print("Testing [0, 2, 0]: ");
        ListNode case2 = new ListNode(0, new ListNode(2, new ListNode(0)));
        printList(sol.sortList(case2));
    }
}