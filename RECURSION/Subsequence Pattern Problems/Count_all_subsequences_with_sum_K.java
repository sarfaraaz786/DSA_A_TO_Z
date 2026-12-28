public class Count_all_subsequences_with_sum_K {
    int check(int[] nums, int idx, int k, int sum) {
        if(idx == nums.length) {
            if(sum == k) {
                return 1;
            }
            return 0;
        }
        // include
        sum += nums[idx];
        int include = check(nums, idx+1, k, sum);

        sum -= nums[idx];
        // exclude
        int exclude = check(nums, idx+1, k, sum);

        return include + exclude;
    }
    int countSubsequenceWithTargetSum(int[] nums, int k) {
        int sum = 0;
        int idx = 0;
        return check(nums, idx, k, sum);
    }
    void main() {
        int[] nums = {1,2,3,4,5};
        int k = 8;

        int count = countSubsequenceWithTargetSum(nums, k);

        IO.print(count);
    }    
}
