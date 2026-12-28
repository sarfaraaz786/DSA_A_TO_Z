class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
    }
}

public class Delete_Node_With_Value_X {
    public static ListNode deleteNodeWithValueX(ListNode head, int X) {
        if (head == null) {
            return null;
        }

        if (head.data == X) {
            return head.next;
        }

        ListNode temp = head;

        while (temp.next != null && temp.next.data != X) {
            temp = temp.next;
        }

        if (temp.next == null) {
            return head;
        }

        temp.next = temp.next.next;

        return head;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(10);
        head.next = new ListNode(20);
        head.next.next = new ListNode(30);
        head.next.next.next = new ListNode(40);

        int X = 30;

        head = deleteNodeWithValueX(head, X);

        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }
}
