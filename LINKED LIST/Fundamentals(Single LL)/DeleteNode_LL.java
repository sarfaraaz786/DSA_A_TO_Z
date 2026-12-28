public class DeleteNode_LL {
    static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }    

    Node DeleteNode(Node head, int x) {
        if(x == 1) {
            return head.next;
        }

        Node temp = head;
        for(int i=1;i<x-1;i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;
    }
    void main() {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        Node head = a;
        int x = 3;
        Node temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
        IO.println();

        head = DeleteNode(head, x);

        temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
