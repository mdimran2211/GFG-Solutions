/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node reverseList(Node head) {
        // code here
        Node p = null;
        Node c = head;
        while(c!=null){
            Node n = c.next;
            c.next = p;
            p = c;
            c  = n;
        }
        return p;
    }
}
