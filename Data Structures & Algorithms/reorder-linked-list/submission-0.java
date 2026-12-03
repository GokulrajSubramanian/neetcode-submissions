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
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode newHead = slow.next;
        slow.next=null;
        ListNode current =newHead;
        ListNode prev=null;
        ListNode next;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        while(prev!=null){
            ListNode firstNext = head.next;
            ListNode secondNext = prev.next;
            head.next=prev;
            prev.next=firstNext;
            head=firstNext;
            prev=secondNext;

        }

    }
}
