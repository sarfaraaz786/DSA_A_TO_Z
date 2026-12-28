// LEETCODE: 1614

import java.util.Scanner;
import java.util.Stack;

public class Maximum_Nested_Depth_Parentheses {
    static int maxDepth(String s) {
        // 1 method -> Optimal 
        // TC = O(n)
        // SC = O(1)

        // int depth = 0;
        // int maxDepth = 0;
        // for(int i=0;i<s.length();i++) {
        //     char ch = s.charAt(i);

        //     if(ch == '(') {
        //         depth++;
        //         maxDepth = Math.max(depth, maxDepth);
        //     }
        //     if(ch == ')') {
        //         depth--;
        //     }
        // }
        // return maxDepth;

        // 2 Method-> Using Stack
        // TC = O(n)
        // SC = O(n)    // worst case: all '('

        int maxDepth = 0;
        Stack<Character> st = new Stack<>();

        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);

            if(ch == '(') {
                st.push(ch);
            }

            if(ch == ')') {
                maxDepth = Math.max(maxDepth, st.size());
                st.pop();
            }
        }

        return maxDepth;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s;
        System.out.println("Enter String : ");
        s = sc.next();

        int ans = maxDepth(s);
        System.out.println(ans);
    }
}
