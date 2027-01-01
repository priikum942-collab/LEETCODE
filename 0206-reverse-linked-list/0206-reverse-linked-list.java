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

    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        ListNode forward = (curr == null) ? null : curr.next;

        return solve(prev, curr, forward);
    }
}
