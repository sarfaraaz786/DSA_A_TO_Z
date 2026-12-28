// LEETCODE: 162
int findPeakElement(int[] nums) {
    // Brute force TC = O(n)
    // if(nums.length == 1) return 0;
    // for(int i=0;i<nums.length;i++) {
    //     if(i==0) {
    //         if(nums[i] > nums[i+1]) return i;
    //     }
    //     else if(i==nums.length - 1) {
    //         if(nums[i] > nums[i-1]) return i;
    //     } else {
    //         if(nums[i] > nums[i-1] && nums[i] > nums[i+1]) return i;
    //     }
    // }


    // Binary Search TC = O(logn)
    int n = nums.length;
    if(n == 1) return 0;
    if(nums[0] > nums[1]) return 0;
    if(nums[n-1] > nums[n-2]) return n-1;

    int low = 1;
    int high = n-2;

    while(low <= high) {
        int mid = low + (high - low)/2;

        if(nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) return mid;
        // if peak is on the right (means increasing graph)
        else if(nums[mid] > nums[mid - 1]) low = mid + 1;
        // if peak is on the left (means decreasing graph)
        else high = mid - 1;
    }

    return -1;
}
void main() {
    int[] nums = {1,2,1,3,5,6,4};

    int peakEleidx = findPeakElement(nums);
    IO.print("peak element is : " + peakEleidx);
}