// GFG
int findKrotations(int[] nums) {
    int rotations = 0;
    int min = Integer.MAX_VALUE;

    int low = 0;
    int high = nums.length - 1;

    while(low <= high) {
        int mid = low + (high - low)/2;

        if(nums[low] <= nums[mid]) {
            if(nums[low] < min) {
                min = nums[low];
                rotations = low;
            }
            low = mid + 1;
        } else if(nums[mid] <= nums[high]) {
            if(nums[mid] < min) {
                min = nums[mid];
                rotations = mid;
            }
            high = mid - 1;
        }
    }

    return rotations;
}
void main() {
    int nums[] = {4,5,1,2};
    int rotations = findKrotations(nums);

    IO.print("Number of rotations in Nums is : " + rotations);
}