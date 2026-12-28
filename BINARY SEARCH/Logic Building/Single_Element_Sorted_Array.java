public class Single_Element_Sorted_Array {
    static int singleNonDuplicate(int[] nums) {

        // aake krta hu
        // for(int i=0;i<nums.length;i++) {
        //     if(i==0) {
        //         if(nums[i] != nums[i+1]) return nums[i];
        //     } else if(i==nums.length - 1) {
        //         if(nums[i] != nums[i-1]) return nums[i];
        //     } else {
        //         if(nums[i] != nums[i+1] && nums[i] != nums[i-1]) return nums[i];
        //     }
        // }

        // EDGE CASES
        int n = nums.length;
        if(n == 1) return nums[0];
        if(nums[0] != nums[1]) return nums[0];
        if(nums[n-1] != nums[n-2]) return nums[n-1];

        int low = 1;
        int high = n-2;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(nums[mid] != nums[mid + 1] && nums[mid] != nums[mid - 1]) return nums[mid];
            // Eleminate Left Part
            else if((mid % 2 == 0 && nums[mid] == nums[mid + 1]) || (mid % 2 == 1 && nums[mid] == nums[mid - 1])) {
                low = mid + 1;
            } else high = mid - 1;
        }

        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,2,2,3,3,4,5,5,6,6};

        int ans = singleNonDuplicate(nums);
        System.out.println("Single Non Duplicate element is : " + ans);
    }
}
