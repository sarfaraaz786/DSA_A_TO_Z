// LEETCODE: 35
public class Search_Insert_Position {
    int searchInsert(int[] nums, int target) {
        int low = 0; // track expected index if target not present in nums
        int high = nums.length-1;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[mid] == target) {
                return mid;
            } else if(nums[mid] < target) {
                low = mid + 1;
            } else high = mid - 1;
        }

        return low;
    }
    void main() {
        int nums[] = {1,3,5,6};
        int target = 7;

        int ansIdx = searchInsert(nums,target);
        IO.print("Index is : " + ansIdx);
    }    
}
