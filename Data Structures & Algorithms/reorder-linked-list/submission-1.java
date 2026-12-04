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
    public void reorderList(ListNode head) {
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode secondHalf= slow.next;
        ListNode prev=slow.next=null;

        while(secondHalf!=null){
            ListNode tmp= secondHalf.next;
            secondHalf.next=prev;
            prev=secondHalf;
            secondHalf=tmp;
        }
        ListNode fastHalf= head;
        secondHalf=prev;

        while(secondHalf!=null){
            ListNode secondHalfNext=secondHalf.next;
            ListNode fastHalfNext=fastHalf.next;

            fastHalf.next=secondHalf;
            secondHalf.next=fastHalfNext;

            secondHalf=secondHalfNext;
            fastHalf=fastHalfNext;
        }
    }
}
