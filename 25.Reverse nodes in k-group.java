class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) return head;

        ListNode temp = head;

        // Check whether k nodes exist
        for (int i = 0; i < k; i++) {
            if (temp == null) return head;
            temp = temp.next;
        }

        ListNode prev = null;
        ListNode curr = head;

        // Reverse the current group
        for (int i = 0; i < k; i++) {
            ListNode front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }

        // Connect to the remaining groups
        head.next = reverseKGroup(curr, k);

        return prev;
    }
}
