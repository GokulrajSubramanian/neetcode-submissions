/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null) return null;
        Node current = head;
        while(current!=null){
            Node next= current.next;
            current.next = new Node(current.val);
            current.next.next=next;
            current=next;
        }
        current = head;
        while(current!=null){
            Node copy = current.next;
            if(current.random!=null){
                copy.random=current.random.next;
            }
            current=copy.next;
        }
        current= head;
        Node copyHead = current.next;
        while(current!=null){
            Node copy=current.next;
            Node nextOriginal = copy.next;
            current.next=nextOriginal;
            copy.next=(nextOriginal!=null)?nextOriginal.next:null;
            current=nextOriginal;  
        }
        return copyHead;
    }
}
