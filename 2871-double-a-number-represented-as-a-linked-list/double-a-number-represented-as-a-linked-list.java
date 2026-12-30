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
    public ListNode doubleIt(ListNode head) {
 head = reverse(head);
        
        ListNode temp = head;
        ListNode prev = null;
        int carry = 0;
        
        // 2. Double each digit and track carry
        while (temp != null) {
            int sum = (temp.val * 2) + carry;
            temp.val = sum % 10;
            carry = sum / 10;
            
            prev = temp;
            temp = temp.next;
        }
        
        // 3. Add a new node if there is a leftover carry (e.g., 999 * 2 = 1998)
        if (carry > 0) {
            prev.next = new ListNode(carry);
        }
        
        // 4. Reverse back to original order
        return reverse(head);
    
    }
    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
        return prev;
    }
}