public class Maximum_Produxt_SubArray {
    static int maxProduct(int[] nums) {
        // BRUTE FORCE O(n2)
        // int maxProduct = 1;
        // for(int i=0;i<nums.length;i++) {
        //     int product = 1;
        //     for(int j=i;j<nums.length;j++) {
        //         product = product * nums[j];
        //         maxProduct = Math.max(product, maxProduct);
        //     }
        // }
        // return maxProduct;


        // OPTIMAL O(n)
        int leftProduct = 1;
        int rightProduct = 1;
        int ans = nums[0];

        for(int i=0;i<nums.length;i++) {
            leftProduct = leftProduct == 0 ? 1 : leftProduct;
            rightProduct = rightProduct == 0 ? 1 : rightProduct;

            leftProduct *= nums[i];
            rightProduct *= nums[nums.length - 1 - i];

            ans = Math.max(ans, Math.max(leftProduct, rightProduct));
        }

        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {2,3,-2,0,-4,9,-3};
        int ans = maxProduct(nums);
        System.out.print(ans);
         
    }
}
