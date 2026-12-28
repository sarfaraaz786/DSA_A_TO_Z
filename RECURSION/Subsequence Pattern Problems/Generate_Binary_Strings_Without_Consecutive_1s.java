// GFG and LEETCODE:3211

import java.util.ArrayList;

public class Generate_Binary_Strings_Without_Consecutive_1s {
    void generate(int n, StringBuilder sb, ArrayList<String> ans) {

        if(sb.length() == n) {
            ans.add(sb.toString());
            return;
        }

        // Append 0 
        sb.append('0');
        generate(n, sb, ans);
        sb.deleteCharAt(sb.length() - 1);

        // append 1 only if last character is not 1
        if(sb.length() == 0 || sb.charAt(sb.length() - 1) != '1') {
            sb.append('1');
            generate(n, sb, ans);
            sb.deleteCharAt(sb.length() - 1);
        }

        return;

    }
    ArrayList<String> generateBinaryStrings(int n) {
        ArrayList<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder("");
        generate(n, sb, ans);
        return ans;

    }
    void main() {
        int n = 3;
        ArrayList<String> ans = generateBinaryStrings(n);

        IO.print(ans.toString());
    }
}
