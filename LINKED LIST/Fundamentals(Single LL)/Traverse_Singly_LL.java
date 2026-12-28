public class Traverse_Singly_LL {
    static class Node{
        int data;
        Node next;

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }   
    }
    static void TraverseLL(Node head) {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(5, null);
        Node b = new Node(4, null);
        Node c = new Node(3, null);
        Node d = new Node(1, null);
        Node e = new Node(0, null);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        Node head = a;

        TraverseLL(head);

    }
}
