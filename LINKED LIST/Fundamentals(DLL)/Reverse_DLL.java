// IMP (TUF) and GFG


public class Reverse_DLL {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }

    Node reverseDLL(Node head) {
        // Stack Method -> TC = O(2n) and SC = O(n)

        // Stack<Integer> s = new Stack<>();
        // Node temp = head;

        // while(temp != null) {
        //     s.push(temp.data);
        //     temp = temp.next;
        // }

        // temp = head;

        // while(temp != null && !s.isEmpty()) {
        //     temp.data = s.pop();
        //     temp = temp.next;
        // }

        // return head;



        
        // Method 2 More Optimal 
        // TC = O(n) and SC = O(1)

        if(head == null && head.next == null) {
            return head;
        }

        Node last = null;
        Node currNode = head;
        
        while(currNode != null) {
            last = currNode.prev;
            currNode.prev = currNode.next;
            currNode.next = last;

            currNode = currNode.prev;
        }

        return last.prev;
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

        head = reverseDLL(head);

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }   
    }

}
