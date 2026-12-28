public class Sum_of_Array_Elements_II {
    int arraySum(int[] nums, int si, int ei) {
        if(si > ei) return 0;
        int sum = nums[si] + arraySum(nums, si+1, ei);
        return sum;
    }
    void main() {
        int[] nums = {1,2,3,4,5};
        int ans = arraySum(nums,0,nums.length-1);
        IO.print(ans);
    }
}
