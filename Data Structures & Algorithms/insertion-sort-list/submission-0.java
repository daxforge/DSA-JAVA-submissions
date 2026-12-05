
class Solution {
    public ListNode insertionSortList(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode current = head;

        while (current != null) {

            ListNode prev = dummy;

            // Find correct position
            while (prev.next != null &&
                   prev.next.val <= current.val) {
                prev = prev.next;
            }

            // Save next node
            ListNode next = current.next;

            // Insert current node
            current.next = prev.next;
            prev.next = current;

            // Move to next node
            current = next;
        }

        return dummy.next;
    }
}
