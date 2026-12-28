
public class First_And_Last_Occurence {
    static int lower_Bound(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int lowerIdx = nums.length;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] >= target) {
                lowerIdx = mid;
                high = mid - 1;
            } else if(nums[mid] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }
        return lowerIdx;
    }
    static int upper_Bound(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int upperIdx = nums.length;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] > target) {
                upperIdx = mid;
                high = mid - 1;
            } else if(nums[mid] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return upperIdx;
    }
    static int[] searchRange(int[] nums, int target) {
        // 1 Approach using Lower And Upper Bound TC = O(logn)
        // int upperBound = upper_Bound(nums, target);
        // int lowerBound = lower_Bound(nums, target);
        
        // if(lowerBound == nums.length || nums[lowerBound] != target) return new int[]{-1,-1};
        // return new int[]{lowerBound, upperBound-1};


        // 2 Approach Using Standard Binary earch
        int low = 0;
        int high = nums.length - 1;
        int start = -1;
        while(low <= high) {
            int mid = low +(high - low)/2;
            if(nums[mid] == target) {
                start = mid;
                high = mid - 1;
            } else if(nums[mid] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }

        int end = -1;
        low = 0;
        high = nums.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums[mid] == target) {
                end = mid;
                low = mid + 1;
            } else if(nums[mid] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return new int[]{start, end};

    }
    public static void main(String[] args) {
        int nums[] = {5,7,7,8,8,8,10};
        int target = 8;

        int[] ans = searchRange(nums, target);
        System.out.print("First and Last Occurence is: " + ans[0] + " " + ans[1]);
    }
}
