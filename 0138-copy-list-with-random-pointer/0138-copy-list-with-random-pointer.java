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
        if(head == null) return null;
        HashMap<Node,Node> map = new HashMap<>();
        Node curr = head;
        Node newNode = new Node(0);
        Node dummy = newNode;
        newNode.val = curr.val;
        map.put(curr,newNode);
        while(curr.next != null) {
            Node nxt = new Node(0);
            newNode.next = nxt;
            newNode = newNode.next;
            curr = curr.next;
            newNode.val = curr.val;
            map.put(curr,newNode);
        }
        curr = head;
        while(curr != null) {
            if(map.get(curr.random) != null)
                map.get(curr).random = map.get(curr.random);
            else
                map.get(curr).random = null;
            curr = curr.next;
        }
        return dummy;
    }
}