class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
    }
}

public class Delete_Kth_Node {
    public static ListNode deleteKthNode(ListNode head, int k) {
        if (head == null || k <= 0) {
            return head;
        }

        if (k == 1) {
            return head.next;
        }

        ListNode temp = head;

        for (int i = 1; i < k - 1 && temp.next != null; i++) {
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

        int k = 3;

        head = deleteKthNode(head, k);

        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }
}
