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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null)return null;

        int count=0;
        ListNode curr=head;
        while(curr!=null){
            curr=curr.next;
            count++;
        }
      
        int count2=1;
        int del=count-n+1;
        if(del==1)return head.next;
        curr=head;
        ListNode prev=null;
        while(curr!=null){
            if(count2==del){
                prev.next=curr.next;
            }
            prev=curr;
            curr=curr.next;
            count2++;
        }
        return head;
    }   
}