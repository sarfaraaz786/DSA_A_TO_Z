
import java.util.Scanner;

public class Check_if_String_is_Palindrome_or_Not {
    boolean isPalindrome(String s, int si, int ei) {
        if(si > ei) return true;

        if(s.charAt(si) == s.charAt(ei)) {
            return isPalindrome(s, si+1, ei-1);
        } else return false;
    }
    void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        boolean ans = isPalindrome(s, 0, s.length() -1);
        IO.print(ans);
    }    
}
