
// GFG
public class Upper_Bound {
    int upperBound(int[] nums, int x) {
        int low = 0;
        int high = nums.length - 1;
        int ans = nums.length;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[mid] > x) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    void main() {
        int nums[] = {1,1,2,3,4,5,6,7,8,9};
        int x = 1;
        int upperBoundIdx = upperBound(nums,x);
        IO.print("Upper Bound: " + upperBoundIdx);
    }
}
