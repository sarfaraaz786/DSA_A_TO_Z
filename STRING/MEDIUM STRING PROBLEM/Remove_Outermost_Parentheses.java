// LEETCODE: 1021

public class Remove_Outermost_Parentheses {
    static String RemoveOutermostParentheses(String s) {
        // Using Stack
        // Stack<Character> st = new Stack<>();
        // StringBuilder sb = new StringBuilder();

        // for(int i=0;i<s.length();i++) {
        //     if(s.charAt(i) == '(') {
        //         if(!st.isEmpty()) {
        //             sb.append(s.charAt(i));
        //         }
        //         st.push(s.charAt(i));
        //     } else {
        //         st.pop();
        //         if(!st.isEmpty()) {
        //             sb.append(s.charAt(i));
        //         }
        //     }
        // }
        // return sb.toString();


        // WithOut Using Stack
        StringBuilder sb = new StringBuilder();
        int depth = 0;

        for(int i=0;i<s.length();i++) {
            if(s.charAt(i) == '(') {
                if(depth != 0) {
                    sb.append(s.charAt(i));
                }
                depth++;
            } else {
                depth--;
                if(depth != 0) {
                    sb.append(s.charAt(i));
                }
            }
        }

        return sb.toString();
    }
    public static void main(String[] args) {
        String s = "(()()())(()())()";
        String ans = RemoveOutermostParentheses(s);
        System.out.println(ans);
    }
}
