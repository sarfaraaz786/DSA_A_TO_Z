// GFG
public class Convert_Array_To_DLL {
    static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }
    Node createDLL(int arr[]) {
        if(arr.length == 0) return null;

        Node head = new Node(arr[0]);
        Node temp = head;
        for(int i=1;i<arr.length;i++) {
            Node newNode = new Node(arr[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }

        return head;
    }
    void main() {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};

        Node head = createDLL(arr);

        Node temp = head;
        IO.print("Null <- ");
        while(temp != null) {
            IO.print(temp.data + " <-> ");
            temp = temp.next;
        }
        IO.print("Null");
    }
}
