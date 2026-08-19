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
    public ListNode modifiedList(int[] nums, ListNode head) {
        HashSet<Integer> set = new HashSet<>();
        for(int i: nums)
            set.add(i);
        while(head != null && set.contains(head.val)) {
            head = head.next;
        }
        ListNode curr = head;
        ListNode dummy = curr;
        while(curr != null && curr.next != null) {
            while(curr.next != null && set.contains(curr.next.val)) {
                curr.next = curr.next.next;
            }
            curr = curr.next;
        }
        return dummy;
    }
}