
// GFG
public class Lower_Bound {
    int lowerBound(int[] nums, int x) {
        // Binary Search TC O(logn)
        int low = 0;
        int high = nums.length - 1;
        int ans = nums.length;

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] >= x) {
                ans = mid;
                high = mid - 1;
            } else low = mid + 1;
        }
        return ans;
    }
    void main() {
        int nums[] = {1,1,2,3,4,5,6,7,8};
        int x = 1;
        int lowerBoundIdx = lowerBound(nums,x);
        IO.print("Lower Bound: "+ lowerBoundIdx);
    }
}
