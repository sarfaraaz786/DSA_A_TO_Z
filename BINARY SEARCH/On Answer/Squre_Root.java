// LEETCODE: 69
public class Squre_Root {
    public static int floorSqrt(int n) {
        // Brute Force O(n);
        // int ans = -1;
        // for(int i=0;i<=n;i++) {
        //     if(i * i == n) return i;
        //     else if(i * i < n) {
        //         ans = i;
        //     }
        // }
        // return ans;


        
        // Binary Search O(logn)
        int ans = -1;
        int low = 0;
        int high = n;
        while(low <= high) {
            int mid = low + (high - low)/2;

            if((long)mid * mid == n) return mid;
            else if((long)mid * mid < n) {
                ans = mid;
                low = mid + 1;
            } else high = mid - 1;
        }

        return ans;
    }
    public static void main(String[] Args) {
        int n = 50;
        int ans = floorSqrt(n);

        System.out.println("Floor_Sqrt Value is : " + ans);
    }
}
