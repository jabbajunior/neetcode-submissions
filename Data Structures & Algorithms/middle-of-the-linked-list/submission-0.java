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
        // Return middle of linked list, if two nodes, return the second middle

        // Brute force, go through once to get length, then 2nd time to go through until middle

        // How to use two pointer to do it?? 
        // Cannot start from opposiute ends since singly linked list
        // 

        // For every 2 nodes fast moves, slow moves 1

        ListNode slow = head, fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }
}