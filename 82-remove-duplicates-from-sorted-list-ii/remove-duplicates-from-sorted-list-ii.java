class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode temp1 = dummy;
        ListNode temp = head;

        while (temp != null) {
            // Check if current node is the start of duplicates
            if (temp.next != null && temp.val == temp.next.val) {
                int req = temp.val;
                // Add 'temp != null' check to avoid NullPointerException
                while (temp != null && temp.val == req) {
                    temp = temp.next;
                }
                // Sever link to the skipped duplicates
                temp1.next = null;
            } else {
                // Attach the single unique node (even if it's the last node)
                temp1.next = temp;
                temp1 = temp1.next;
                temp = temp.next;
            }
        }
        
        return dummy.next;
    }
}
