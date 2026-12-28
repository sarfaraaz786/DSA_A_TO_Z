public class Insertion_In_LL {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node InsertAtPos(Node head, int pos, int val) {
        Node newNode = new Node(val);
        if(pos == 1) {
            newNode.next = head;
            head = newNode;
            return head;
        }
        Node temp = head;
        for(int i=1;i<pos - 1;i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        return head;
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
        int pos = 2;
        int val = 5;
        head = InsertAtPos(head, pos, val);

        Node temp =  head;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }


}
