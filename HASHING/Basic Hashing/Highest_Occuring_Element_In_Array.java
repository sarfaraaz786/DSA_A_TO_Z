import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Highest_Occuring_Element_In_Array {
    int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int maxFreq = -1;
        for(int freq: map.values()) {
            maxFreq = Math.max(maxFreq, freq);
        }
        int max = Integer.MAX_VALUE;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if(maxFreq == entry.getValue()) {
                max = Math.min(max, entry.getKey());
            } 
        }

        return max;
    }
    void main() {
        Scanner sc = new Scanner(System.in);
        int n;
        IO.print("Enter the size of nums: ");
        n = sc.nextInt();
        int[] nums = new int[n];
        
        IO.print("Enter the element in nums : ");
        for(int i=0;i<nums.length;i++) {
            nums[i] = sc.nextInt();  
        }
        int ans = mostFrequentElement(nums);
        IO.print("most Frequent Element in the nums is : " + ans);
    }       
}
