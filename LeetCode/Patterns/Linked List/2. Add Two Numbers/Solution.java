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
        int carry=0;
        ListNode first=l1;
        ListNode second=l2;

        ListNode dummy=new ListNode(0);
        ListNode third=dummy;

        while(first!=null || second!=null || carry!=0){
            int val1;
            int val2;
            if (first!=null){
                val1=first.val;
            }
            else{
                val1=0;
            }
            if (second!=null){
                val2=second.val;
            }
            else{
                val2=0;
            }
            int sum=val1+val2+carry;
            carry=sum/10;
            third.next=new ListNode(sum%10);
            if(first!=null){
                first=first.next;
            }
            if(second!=null){
                second=second.next;
            }
            third=third.next;
        }
        return dummy.next;


    }
}