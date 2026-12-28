import java.util.HashMap;
public class Sum_of_Highest_and_Lowest_Frequency {
    int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int num: nums) {
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int minFreq = Integer.MAX_VALUE;
        for(int freq: map.values()) {
            maxFreq = Math.max(freq, maxFreq);
            minFreq = Math.min(freq, minFreq);
        }

        return maxFreq + minFreq;
    }
    void main() {
        int[] nums = {1, 2, 2, 3, 3, 3};
        int ans = mostFrequentElement(nums);
        IO.print("Sum of Highest and Lowest Frequency is : " + ans);
    }    
}
