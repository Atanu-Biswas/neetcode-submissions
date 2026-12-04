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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy= new ListNode();
        ListNode res= dummy;
        int carry=0;
        while(l1!=null || l2!=null){

            int val1=(l1!=null)?l1.val:0;
            int val2=(l2!=null)?l2.val:0;
            int sum=val1+val2+carry;
            carry=0;

            if(sum<10){
                ListNode node= new ListNode(sum);
                res.next=node;
            }else{
                ListNode node= new ListNode(sum-10);
                carry=1;
                res.next=node;
            }

            res=res.next;

            if(l1!=null) l1=l1.next;
            if(l2!=null) l2=l2.next;
        }

        if(carry!=0){
            ListNode node= new ListNode(carry);
            res.next=node;
        }
        return dummy.next;
    }
}
