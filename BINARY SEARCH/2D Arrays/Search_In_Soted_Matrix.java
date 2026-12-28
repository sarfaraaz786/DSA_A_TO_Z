// LEETCODE: 74
public class Search_In_Soted_Matrix {
    boolean binarySearch(int[] mat, int target) {
        int low = 0;
        int high = mat.length - 1;

        while(low <= high) {
            int mid = low + (high - low)/2;

            if(mat[mid] == target) {
                return true;
            } else if(mat[mid] < target) {
                low = mid + 1;
            } else high = mid - 1;
        }
        return false;
    }
    boolean searchMatrix(int[][] mat, int target) {
        // BRUTE FORCE O(n*m)
        // for(int i=0;i<mat.length;i++) {
        //     for(int j=0;j<mat[0].length;j++) {
        //         if(mat[i][j] == target) {
        //             return true;
        //         } else if(mat[i][j] > target) {
        //             return false;
        //         }
        //     }
        // }
        // return false;


        // Binary Search O(logn * logm)
        int low = 0;
        int high = mat.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;

            if(mat[mid][0] <= target && target <= mat[mid][mat[0].length - 1]) {
                return binarySearch(mat[mid], target);
            } else if(mat[mid][0] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return false;
    }
    void main() {
        int[][] mat = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };
        int target = 2;

        boolean isPresent = searchMatrix(mat,target);
        IO.print("Is Target Present: "+ (isPresent ? "yes": "no"));

    }
}
