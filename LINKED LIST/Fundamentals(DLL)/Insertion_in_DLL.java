public class Insertion_in_DLL {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }

    Node insertAtPos(Node head, int p, int x) {
        Node newNode = new Node(x);
        if(head == null) {
            return newNode;
        }

        Node temp = head;

        for(int i=0;i<p;i++) {
            if(temp == null) return head; // only if p is greater than DLL length
            temp = temp.next;
        }

        if(temp.next == null) {
            temp.next = newNode;
            newNode.prev = temp;
            return head;
        }
        
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
        return head;
    }
    void main() {
        Node head = new Node(1);

        Node second = new Node(5);
        Node third = new Node(2);
        Node fourth = new Node(9);

        head.next = second;
        second.prev = head;

        second.next = third;
        third.prev = second;

        third.next = fourth;
        fourth.prev = third;
        
        // Print DLL
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        IO.print('\n');
        int p = 2;
        int x = 10;
        head = insertAtPos(head, p, x);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }     
    }   
}
