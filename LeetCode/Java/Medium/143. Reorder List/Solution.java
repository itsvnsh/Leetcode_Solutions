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
        ListNode fast=head;
        
        if(head==null || head.next==null ){
            return;
        }

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode head2=slow.next;
        slow.next=null;

        ListNode curr=head2;
        ListNode prev2=null;
        //reverse head2
        while(curr!=null){
            ListNode temp=curr.next;
            curr.next=prev2;
            prev2=curr;
            curr=temp;
        }
        head2=prev2;
        //join head to head2
        while(head!=null && head2!=null){
            ListNode curr1=head;
            ListNode curr2=head2;
            head=head.next;
            curr1.next=curr2;
            head2=head2.next;
            curr2.next=head;

        }
 
        
    }
}