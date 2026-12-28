// LEETCODE: 1283
public class Find_Smallest_Divisor {
    static double Sum(int divisor, int[] nums) {
        double sum = 0;
        for(int i=0;i<nums.length;i++) {
            sum = sum + Math.ceil((double) nums[i]/divisor);
        }

        return sum;
    }
    static int smallestDivisor(int[] nums, int limit) {

        // Brute force TC = O()
        // int max = Integer.MIN_VALUE;
        // for(int i=0;i<nums.length;i++) {
        //     max = Math.max(max,nums[i]);
        // }
        // for(int i=1;i<=max;i++) { // it is my divisor
        //     double sum = 0;
        //     for(int j=0;j<nums.length;j++) {
        //         sum = sum + Math.ceil((double)nums[j]/i);
        //     }
        //     if(sum <= limit) return i;
        // }

        // return -1;




        // BINARY SEARCH TC = O(n+ n*log(max_value))
        int ans = -1;
        int low = 1;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++) {
            max = Math.max(max,nums[i]);
        }
        int high = max;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(Sum(mid,nums) <= limit) {
                ans = mid;
                high = mid - 1;
            } else low = mid + 1;
        }

        return ans; // or directly return low;
    }
    public static void main(String[] args) {
        int nums[] = {44,22,33,11,1};
        int limit = 5;
        int ans = smallestDivisor(nums, limit);

        IO.print("Smallest Divisor is: " + ans);
    }
}
