// TUF/GFG
public class Floor_And_Ceil_In_Sorted_Array {
    int[] getFloorAndCeil(int[] nums, int x) {
        int small = -1;
        int big = -1;
        int low = 0;
        int high = nums.length - 1;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[mid] == x) {
                small = big = nums[mid];
                break;
            } else if(nums[mid] < x) {
                small = nums[mid];
                low = mid + 1;
            } else {
                big = nums[mid];
                high = mid - 1;
            }
        }

        return new int[]{small, big};
    }
    void main() {
        int nums[] = {3,4,4,7,8,10};
        int x = 5;

        int []ans = getFloorAndCeil(nums, x);
        IO.print("Floor and Ceil Value is: " + ans[0] + " " +ans[1]);
    }
}
