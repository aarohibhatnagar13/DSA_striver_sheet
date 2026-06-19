import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) {
        List<List<Integer>> result = new ArrayList<>();
        
        // Edge case: Empty list or single node cannot form a pair
        if (head == null || head.next == null) {
            return result;
        }
        
        ListNode left = head;
        ListNode tail = head;
        
        // 1. Move tail pointer to the last node
        while (tail.next != null) {
            tail = tail.next;
        }
        ListNode right = tail;
        
        // 2. Two pointer approach moving inward
        while (left != right && right.next != left) {
            int currentSum = left.val + right.val;
            
            if (currentSum == target) {
                // Correct pair ordering: [smaller, larger]
                result.add(Arrays.asList(left.val, right.val));
                
                // Move both pointers inward
                left = left.next;
                right = right.prev; // Step backward
            } 
            else if (currentSum < target) {
                // Sum is too small, increase value by moving left forward
                left = left.next;
            } 
            else {
                // Sum is too large, decrease value by moving right backward
                right = right.prev; // Step backward
            }
        }
        
        return result;
    }
}