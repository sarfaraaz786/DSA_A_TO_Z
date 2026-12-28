// GFG

import java.util.HashMap;

public class Longest_Subarray_With_Sum_k {
    public static int longestSubarray(int[] nums, int k) {
        // BRUTE FORCE O(n2)
        // int maxLen = 0;
        
        // for(int i=0;i<nums.length;i++) {
        //     int sum = 0;
        //     for(int j=i;j<nums.length;j++) {
        //         sum += nums[j];
        //         if(sum == k) {
        //             maxLen = Math.max(maxLen, j-i+1);
        //         }
        //     }
        // }
        // return maxLen;

        // BETTER O(n)
        int maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for(int i=0;i<nums.length;i++) {
            sum += nums[i];
            if(sum == k) {
                maxLen = Math.max(maxLen, i+1);
            }

            int value = sum - k;
            if(map.containsKey(value)) {
                int len = i - map.get(value);
                maxLen = Math.max(len, maxLen);
            }

            
            if(!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return maxLen;

    }
    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, -10};
        int k = 15;
        int maxLen = longestSubarray(nums,k);
        System.out.println("Longest Subarray: " + maxLen);
    }
}
