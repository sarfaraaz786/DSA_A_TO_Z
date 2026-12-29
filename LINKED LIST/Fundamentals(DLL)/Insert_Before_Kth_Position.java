// TUF
public class Insert_Before_Kth_Position {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }

    Node insertBeforeKthPosition(Node head, int x, int k) {
        Node newNode = new Node(x);
        if(head == null) {
            return newNode;
        }

        if(k == 1) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            return head;   
        }

        Node temp = head;

        for(int i=1;i<k;i++) {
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
        int k = 3;
        int x = 12;
        head = insertBeforeKthPosition(head, x, k);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }   
    }
}
