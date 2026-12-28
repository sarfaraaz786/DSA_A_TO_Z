
import java.util.HashMap;
import java.util.Map;

public class Second_Highest_Occurring_Element {
    int secondMostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = -1;
        int secondMaxFreq = -1;
        for(int freq : map.values()) {
            if(maxFreq < freq) {
                secondMaxFreq = maxFreq;
                maxFreq = freq;
            } else if(freq > secondMaxFreq && freq < maxFreq) {
                secondMaxFreq = freq;
            }
        }

        if(secondMaxFreq == -1) return -1;

        int secondMax = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {  
            if(secondMaxFreq == entry.getValue()) {
                secondMax = Math.min(secondMax, entry.getKey());
            }
        }

        return secondMax;
    }
    void main() {
        int nums[] = {1, 2, 2, 2, 3, 3, 4, 4};

        int ans = secondMostFrequentElement(nums);
        IO.print("Second Most Frequent Element is : " + ans);
    }
}
