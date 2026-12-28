public class Rotate_String {
    static String reverse(String s, int i, int j) {
        char[] arr = s.toCharArray();
        while(i<j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return new String(arr);
    }
    boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) {
            return false;
        }

        // for(int i=0;i<s.length();i++) {
        //     String p = reverse(s,0,s.length()-1);
        //     p = reverse(p,0,i-1);
        //     p = reverse(p,i,s.length()-1);
        //     if(p.equals(goal)) return true;
        // }
        // return false;


        
        // for(int i=s.length()-1;i>=0;i--) {
        //     char lastChar = s.charAt(s.length()-1);
        //     s = lastChar + s;
        //     s = s.substring(0,s.length()-1);
        //     if(s.equals(goal)) return true;
        // }
        // return false;


        s = s + s;
        return s.contains(goal);
    }
    void main() {
        String s = "abcde";
        String goal = "cdeab";

        boolean ans = rotateString(s, goal);

        IO.print(ans);
    }
}
