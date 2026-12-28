// LEETCODE: 3005

import java.util.HashMap;
import java.util.Map;

public class Count_Elements_With_Maximum_Frequency {
    int maxFrequencyElements(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num: nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = Integer.MIN_VALUE;

        for(int freq: map.values()) {
            maxFreq = Math.max(freq, maxFreq);
        }

        int maxCount = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if(maxFreq == entry.getValue()) {
                maxCount += entry.getValue();
            }
        }

        return maxCount;

    }
    void main() {
        int[] nums = {1,2,2,3,1,4};
        int ans = maxFrequencyElements(nums);
        IO.print("Maximum Frequency Elements in Arrays is : " + ans);
    }
}
