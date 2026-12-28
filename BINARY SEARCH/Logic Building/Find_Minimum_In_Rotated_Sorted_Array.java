// GFG
public class Find_Minimum_In_Rotated_Sorted_Array {
    static int findMin(int[] nums) {
        int ans = Integer.MAX_VALUE;
        int low = 0;
        int high = nums.length - 1;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[low] <= nums[mid]) {
                ans = Math.min(ans, nums[low]);
                low = mid + 1;
            } else if(nums[mid] <= nums[high]) {
                ans = Math.min(ans, nums[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {3,4,5,1,2};

        int ans = findMin(nums);
        System.out.println("Minimum Value in Nums is : " + ans);
    }
}
