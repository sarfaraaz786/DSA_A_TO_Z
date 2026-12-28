// GFG
import java.util.Arrays;
import java.util.Stack;

public class Reverse_a_Stack {
    void insertAtBottom(Stack<Integer> st, int ele) {
        if(st.size() == 0) {
            st.push(ele);
            return;
        }
        int element = st.pop();
        insertAtBottom(st, ele);
        st.push(element);
    }
    void reverseStack(Stack<Integer> st) {
        // TC = O(n2)
        if(st.size() == 0) {
            return;
        }
        int element = st.pop();
        reverseStack(st);
        insertAtBottom(st,element);
        return;
    }
    void main() {
        Stack<Integer> st = new Stack<>();
        st.addAll(Arrays.asList(1,2,3,4));
        reverseStack(st);
        IO.print(st.toString());
    }
}
