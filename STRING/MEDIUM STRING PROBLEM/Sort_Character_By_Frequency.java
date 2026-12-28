
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Leetcode: 451

public class Sort_Character_By_Frequency {
    static String SortCharacterByFrequency(String s) {
        // Using HashMap
        // Time Complexity: O(n + k log k), worst case O(n log n)
        // Space Complexity: O(n + k), worst case O(n)
        HashMap<Character, Integer> map = new HashMap<>();

        // Now Count Frequency of Each Characters in String and store in HashMap
        for(int i=0;i<s.length();i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        // Map ki entries ko list mein store kiya
        ArrayList<HashMap.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());

        // list ko sort kiya on the basis of value in decending order 
        list.sort((a,b) -> b.getValue() - a.getValue());

        StringBuilder sb = new StringBuilder();

        // List ke entries pr traverse kiya
        for(Map.Entry<Character, Integer> entry : list) {
            int i = entry.getValue();
            // is character ko append krte rho jab tak isko frequency zero naa ho jae
            while(i > 0) {
                sb.append(entry.getKey());
                i--;
            }
        }

        return sb.toString();

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s;
        System.out.println("Enter String: ");
        s = sc.next();
        System.out.println(s);

        String ans =  SortCharacterByFrequency(s);
        System.out.println(ans);
    }
}