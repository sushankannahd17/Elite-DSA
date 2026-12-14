/*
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
    public Node insertAtBeginning(Node tail, int key) {
        // code here
        Node newNode=new Node(key);
        newNode.next=tail.next;
        tail.next=newNode;
        
        return tail;
    }
}