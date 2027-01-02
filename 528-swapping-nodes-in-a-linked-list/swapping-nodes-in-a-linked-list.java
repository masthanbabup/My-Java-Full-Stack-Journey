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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode temp=head;
        int c=0;
        while(temp!=null){
            c++;
            temp=temp.next;
        }
        int k2=c-k+1;
        int cnt=0;
        temp=head;
        while(temp!=null && cnt!=k-1){
            temp=temp.next;
            cnt++;
        }
        ListNode temp2=head;
        int cnt2=0;
        while(temp2!=null && cnt2!=k2-1){
            temp2=temp2.next;
            cnt2++;
        }
        int swap=temp.val;
        temp.val=temp2.val;
        temp2.val=swap;

        return head;
        
    }
}