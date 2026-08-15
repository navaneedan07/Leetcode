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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode nxt = head;
        for(int i=0; i<n; i++) {
            nxt = nxt.next;
        }
        ListNode curr = new ListNode(0);
        curr.next = head;
        ListNode dummy = curr;
        while(nxt != null) {
            curr = curr.next;
            nxt = nxt.next;
        }
        curr.next = curr.next.next;
        return dummy.next;
    }
}