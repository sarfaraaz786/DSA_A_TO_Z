// LEETCODE:22
import java.util.ArrayList;

public class Generate_Parentheses {
    static ArrayList<String> ans = new ArrayList<>();

    boolean isValid(StringBuilder sb) {
        int count = 0;
        for(int i=0;i<sb.length();i++) {
            if(sb.charAt(i) == '(') count ++;
            else if(sb.charAt(i) == ')') count--;
            if(count < 0) return false;
        }

        return count == 0;
    }
    void generate(StringBuilder sb, int n) {
        if(sb.length() == 2*n) {
            if(isValid(sb)) {
                ans.add(sb.toString());
            }
            return;
        }

        sb.append('(');
        generate(sb,n);
        sb.deleteCharAt(sb.length() - 1);
        
        sb.append(')');
        generate(sb, n);
        sb.deleteCharAt(sb.length() - 1);

        return;
    }
    ArrayList<String> generateParenthesis(int n){
        //your code goes here
        ans.clear();
        StringBuilder sb = new StringBuilder("");
        generate(sb, n);
        return ans;
    }
    void main() {
        int n = 7;
        ArrayList<String> ans = generateParenthesis(n);
        IO.print(ans.toString());
    }
}
