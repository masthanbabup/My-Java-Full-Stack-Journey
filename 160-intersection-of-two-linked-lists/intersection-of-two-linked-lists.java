/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1=headA;
        ListNode temp2=headB;
        int l1=0;
        int l2=0;
        
        while(temp1.next!=null){
            l1++;
            temp1=temp1.next;
        }
        while(temp2.next!=null){
            l2++;
            temp2=temp2.next;
        }
        int len=Math.abs(l1-l2);
        temp1=headA;
        temp2=headB;
         if (l1 > l2) {
            while (len > 0) {
                temp1 = temp1.next;
                len--;
            }
        } else {
            while (len > 0) {
                temp2 = temp2.next;
                len--;
            }
        }

        while (temp1 != temp2) {
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return temp1;
    }
}