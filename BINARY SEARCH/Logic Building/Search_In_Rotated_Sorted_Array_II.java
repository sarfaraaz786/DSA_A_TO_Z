public class Search_In_Rotated_Sorted_Array_II {
    boolean search(int nums[], int target) {
        int low = 0;
        int high = nums.length - 1;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[mid] == target) {
                return true;
            } else if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low ++;
                high --;
            } else if(nums[low] <= nums[mid]) {
                if(nums[low] <= target && target <= nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(nums[mid] <= target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = low - 1;
                }
            }
        }
        return false;
    }

    void main() {
        int nums[] = {3,1,3,3,3,3};
        int target = 1;

        boolean ans = search(nums,target);
        IO.println(ans);
    }
}
