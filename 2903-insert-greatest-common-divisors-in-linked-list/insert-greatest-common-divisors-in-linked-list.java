class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode temp = head;

        while (temp != null && temp.next != null) {
            int a = Math.min(temp.val, temp.next.val);
            int b = Math.max(temp.val, temp.next.val);

            while (b != 0) {
                int var = b;
                b = a % b;
                a = var;
            }

            ListNode x = new ListNode(a);

            x.next = temp.next;
            temp.next = x;


            temp = x.next;
        }

        return head;
    }
}