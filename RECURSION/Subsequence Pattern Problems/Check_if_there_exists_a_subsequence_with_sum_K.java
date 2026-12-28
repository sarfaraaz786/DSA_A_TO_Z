public class Check_if_there_exists_a_subsequence_with_sum_K {
    boolean check(int[] nums, int idx, int k, int sum) {
        // Base case
        if(idx == nums.length) {
            if(sum == k) {
                return true;
            }
            return false;
        }
        // include
        sum += nums[idx];
        if(check(nums, idx+1, k, sum) == true) {
            return true;
        }
        sum -= nums[idx];
        // exclude
        if(check(nums, idx+1, k, sum) == true) {
            return true;
        }

        return false;
    }
    boolean checkSubsequenceSum(int[] nums, int k) {
        int sum = 0;
        int idx = 0;
        return check(nums, idx, k, sum);
    }
    void main() {
        int[] nums = {1, 2, 3, 4, 5};
        int k = 8;
        boolean ans = checkSubsequenceSum(nums, k);
        IO.print(ans);
    }    
}
