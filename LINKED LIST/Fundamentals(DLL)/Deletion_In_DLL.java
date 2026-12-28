// GFG
public class Deletion_In_DLL {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }

    Node delPos(Node head, int k) {
        if(head == null) return null;

        if(k == 1) {
            head = head.next;
            if(head != null) {
                head.prev = null;
            }

            return head;
        }

        Node temp = head;

        for(int i=1;i<k-1;i++) {
            if(temp == null) return head;
            temp = temp.next;
        }

        // delete last element
        if(temp.next.next == null) {
            temp.next = temp.next.next;
            return head;
        }

        temp.next = temp.next.next;
        temp = temp.next;
        temp.prev = temp.prev.prev;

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
        int k = 3;
        head = delPos(head, k);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
