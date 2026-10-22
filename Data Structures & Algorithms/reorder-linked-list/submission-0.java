class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }

        ListNode temp = head;

        while (temp != null && temp.next != null) {

            ListNode curr = temp;

            // Find last node
            while (curr.next.next != null) {
                curr = curr.next;
            }

            // Last node
            ListNode last = curr.next;

            // Remove last node
            curr.next = null;

            // Insert last node after temp
            last.next = temp.next;
            temp.next = last;

            // Move to next original node
            temp = last.next;
        }
    }
}