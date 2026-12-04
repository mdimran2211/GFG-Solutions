/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        // code here
        Node p = head;
        Node c = head;
        while(c != null && c.next != null){
            p = p.next;
            c = c.next.next;
        }
        return p.data;
    }
}
