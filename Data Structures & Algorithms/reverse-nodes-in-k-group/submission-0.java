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
    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode groupPrev = dummy;

        while(true){
            ListNode groupNext = groupPrev.next;
            int count=0;

            for(int i=0; i<k; i++){
                if(groupNext!=null){
                    groupNext=groupNext.next;
                    count++;
                }
            }
            if(count<k){
               break;
            }else{
                ListNode groupStart = groupPrev.next;
                ListNode prev= groupNext;
                ListNode current = groupStart;
                for(int i=0; i<k; i++){
                    ListNode next = current.next;
                    current.next=prev;
                    prev=current;
                    current=next;
                }
                groupPrev.next=prev;
                groupPrev=groupStart;
            }
        }
        return dummy.next;
    }
}
