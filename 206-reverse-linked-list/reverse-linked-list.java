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
    public ListNode reverseList(ListNode head) {
        ListNode temp=head;
        ListNode dummy=new ListNode(0);
        ListNode temp1=dummy;
        if(head==null) return head;
        while(temp != null) {
            ListNode next = temp.next;

            temp.next = temp1.next;
            temp1.next = temp;

            temp = next;
        }return dummy.next;

    }
}