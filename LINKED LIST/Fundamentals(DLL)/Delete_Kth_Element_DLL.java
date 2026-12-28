// GFG
public class Delete_Kth_Element_DLL {

    static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    Node deleteKthElement(Node head, int k) {
        if(head == null) {
            return null;
        }
        if(k == 1) {
            if(head.next == null) {
                return null;
            }
            head = head.next;
            head.prev = null;

            return head;
        }

        Node temp = head;        
        for(int i=1;i<k;i++) {
            if(temp == null) return head;
            temp = temp.next;
        }
        // Now You are at Kth Node
        // Is it a last node
        if(temp.next == null) {
            temp.prev.next = null;
            return head;
        }

        // is it a middle element
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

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

        int k = 2;
        head = deleteKthElement(head, k);


        temp = head;

        while(temp != null) {
            IO.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
