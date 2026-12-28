public class Delete_Node_In_LL {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
        
    }

    static void deleteNode(Node node) {
        node.data = node.next.data;
        node.next = node.next.next;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(5);
        Node c = new Node(2);
        Node d = new Node(9);

        a.next = b;
        b.next = c;
        c.next = d;

        Node head = a;

        deleteNode(c);
        
        Node temp = head;

        while (temp != null) {
            System.err.print(temp.data + " ");
            temp = temp.next;    
        }

    }
}
