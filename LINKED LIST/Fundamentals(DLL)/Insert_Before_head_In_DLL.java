// TUF
public class Insert_Before_head_In_DLL {
    static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }    
    }

    Node insertBeforeHead(Node head, int data) {
        Node newNode = new Node(data);
        if(head == null) {
            return newNode;
        }

        newNode.next = head;
        head.prev = newNode;
        newNode.prev = null;

        head = newNode;

        return head;
    }
    void main() {
        Node a = new Node(1);
        Node b = new Node(3);
        Node c = new Node(4);
        Node d = new Node(7);
        Node e = new Node(10);

        a.next = b;
        b.prev = a;

        b.next = c;
        c.prev = b;

        c.next = d;
        d.prev = c;

        d.next = e;
        e.prev = d;

        Node head = a;
        Node temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
        IO.println();

        int data = 12;
        head = insertBeforeHead(head, data);


        temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
