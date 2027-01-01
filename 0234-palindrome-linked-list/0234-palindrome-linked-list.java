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
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null) {
            fast = fast.next;

            if (fast != null) {
                fast = fast.next;
                slow = slow.next;
            }
        }

        return slow;
    }

    public ListNode solve(ListNode prev, ListNode curr, ListNode forward) {

        // Base case
        if (curr == null) {
            return prev;
        }

        curr.next = prev;
        prev = curr;
        curr = forward;

        // Update forward
        if (curr != null) {
            forward = curr.next;
        }

        return solve(prev, curr, forward);
    }

    public boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        // Find middle
        ListNode middle = middleNode(head);

        // Reverse the second half
        ListNode templist = solve(null, middle, middle.next);

        // Compare
        ListNode temp1 = head;
        ListNode temp2 = templist;

        while (temp2 != null) {

            if (temp1.val != temp2.val) {
                return false;
            }

            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return true;
    }
}