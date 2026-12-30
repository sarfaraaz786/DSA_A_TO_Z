// LEETCODE: 02
public class Add_Two_LL {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node AddTwoLists(Node l1, Node l2) {
        Node dummy = new Node(-100);
        Node temp = dummy;

        int carry = 0;
        while(l1 != null || l2 != null || carry != 0) {
            int sum = 0;

            if(l1 != null) {
                sum += l1.data;
                l1 = l1.next;
            }

            if(l2 != null) {
                sum += l2.data;
                l2 = l2.next;
            }

            sum += carry;
            carry = sum/10;
            Node newNode = new Node(sum%10);
            temp.next = newNode;
            temp = temp.next;
        }

        return dummy.next;
    }
    
    public static void main(String[] args) {

        // First Singly Linked List: 1 -> 3 -> 5
        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(5);

        // Second Singly Linked List: 2 -> 4 -> 6
        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(6);

        // Print First LL
        IO.print("First LL: ");
        Node temp = head1;

        while(temp != null) {
            IO.print(temp.data + " -> ");
            temp = temp.next;
        }
        IO.print("Null\n");

        // Print Second LL
        IO.print("Second LL: ");
        temp = head2;

        while(temp != null) {
            IO.print(temp.data + " -> ");
            temp = temp.next;
        }
        IO.print("Null\n");

        // Call function
        Node newHead = AddTwoLists(head1, head2);

        // Print New LL
        IO.print("Added LL: ");
        temp = newHead;

        while(temp != null) {
            IO.print(temp.data + " -> ");
            temp = temp.next;
        }
        IO.print("Null");
    }

}
