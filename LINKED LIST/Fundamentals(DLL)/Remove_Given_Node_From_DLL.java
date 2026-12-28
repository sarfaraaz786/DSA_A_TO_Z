// TUF
public class Remove_Given_Node_From_DLL {

    static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    void deleteGivenNode(Node node) {
        if(node.prev == null) {
            node.next.prev = null;
            node.next = null;
            return;
        }

        Node temp = node;

        if(temp.next == null) {
            temp.prev.next = null;
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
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

        deleteGivenNode(b);


        temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
