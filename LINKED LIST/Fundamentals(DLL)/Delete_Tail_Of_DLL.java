// TUF
public class Delete_Tail_Of_DLL {
    static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    Node deleteTail(Node head) {
        if(head == null || head.next == null) {
            return null;
        }
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }

        temp.prev.next = null;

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

        head = deleteTail(head);


        temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
