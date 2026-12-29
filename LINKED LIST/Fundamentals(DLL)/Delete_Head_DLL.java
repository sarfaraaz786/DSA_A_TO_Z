// TUF
public class Delete_Head_DLL {
    static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    Node deleteHead(Node head) {
        // TC = O(1)
        if(head == null || head.next == null) return null;

        head = head.next;
        head.prev = null;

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
        head = deleteHead(head);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }   
    }
}
