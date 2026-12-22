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
    public ListNode mergeKLists(ListNode[] lists) {
        
        if (lists.length == 0) {
            return null;
        }

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        for (ListNode node : lists) {
            if (node == null) {
                continue;
            }
            
            pq.offer(node);
        }

        while (!pq.isEmpty()) {
            ListNode next = pq.poll();
            tail.next = next;
            tail = tail.next;

            if (tail.next != null) {
                pq.offer(tail.next);
            }

            tail.next = null;
        }

        return dummy.next;
    }
}