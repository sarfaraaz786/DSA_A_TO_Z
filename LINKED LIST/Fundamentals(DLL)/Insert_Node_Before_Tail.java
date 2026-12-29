
public class Insert_Node_Before_Tail {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }

    Node insertBeforeTail(Node head, int x) {

        // TC = O(n)
        Node newNode = new Node(x);
        if(head == null) {
            return newNode;
        }

        if(head.next == null) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            return head;   
        }

        Node temp = head;

        while(temp.next != null) {
            temp = temp.next;
        }

        temp.prev.next = newNode;
        newNode.next = temp;
        newNode.prev = temp.prev;
        temp.prev = newNode;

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
        int x = 3;
        head = insertBeforeTail(head, x);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }   
    }
}
