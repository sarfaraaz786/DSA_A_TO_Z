
import java.util.ArrayList;
import java.util.Arrays;

public class Reverse_a_String_I {
    void reverse(ArrayList<Character> s, int si, int ei) {
        if(si > ei) return;

        char temp = s.get(si);
        s.set(si,s.get(ei));
        s.set(ei,temp);

        reverse(s, si+1, ei-1);
    }
    void main() {
        ArrayList<Character> s = new ArrayList<>(Arrays.asList('h','e','l','l','o'));

        reverse(s,0,s.size()-1);
        IO.print(s.toString());
    }    
}
