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
/*class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {
        ListNode temp=head;
        ListNode dummy=new ListNode(0);
        ListNode temp1=dummy;
        while(temp!=null){
            boolean remove =false;
            for(int i=0;i<nums.length;i++){
                if(temp.val==nums[i]){
                    remove=true;
                    break;
                }
            }
            if(!remove){
                temp1.next = temp;
                temp1 = temp1.next;
            }
            temp=temp.next;
        }
        temp1.next=null;
        return dummy.next;
    }
}*/
import java.util.*;

class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode temp = dummy;

        while (temp.next != null) {

            if (set.contains(temp.next.val)) {
                temp.next = temp.next.next;
            } 
            else {
                temp = temp.next;
            }
        }

        return dummy.next;
    }
}