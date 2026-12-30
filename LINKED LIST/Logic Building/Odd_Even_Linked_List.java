
public class Odd_Even_Linked_List {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    Node oddEvenList(Node head) {
        // // Brute Force TC = O(2n), SC = O(n)
        // if(head == null || head.next == null) return head;
        // ArrayList<Integer> list = new ArrayList<>();

        // Node temp = head;
        // // Odd index
        // // Insert odd index data in list
        // while(temp != null && temp.next != null) {
        //     list.add(temp.data);
        //     temp = temp.next.next;
        // }

        // if(temp != null) list.add(temp.data);

        // // Even index
        // // Now insert even index node data in list
        // temp = head.next;
        // while(temp != null && temp.next != null) {
        //     list.add(temp.data);
        //     temp = temp.next.next;
        // }

        // if(temp != null) list.add(temp.data);


        // // Replace Node data with List values
        // temp = head;
        // int i = 0;

        // while(temp != null) {
        //     temp.data = list.get(i);
        //     i++;
        //     temp = temp.next;
        // }

        // return head;





        // Optimal TC = O(n) SC = (1)
        if(head == null || head.next == null) return head;

        Node odd = head;
        Node even = head.next;

        Node evenHead = head.next;

        while(even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;


    }
    void main() {
        Node a = new Node(1);
        Node b = new Node(5);
        Node c = new Node(2);
        Node d = new Node(9);

        a.next = b;
        b.next = c;
        c.next = d;
        
        Node head = a;
        Node temp =  head;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        IO.println();

        head = oddEvenList(head);

        temp =  head;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    
}
