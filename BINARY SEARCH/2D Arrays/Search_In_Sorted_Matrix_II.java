// LEETCODE: 240
public class Search_In_Sorted_Matrix_II {
    static boolean binarySearch(int[] mat, int target) {
        int low = 0;
        int high = mat.length - 1;
        while(low <= high) {
            int mid = low + (high - low)/2;

            if(mat[mid] == target) {
                return true;
            } else if(mat[mid] > target) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return false;
    }
    boolean searchMatrix(int[][] mat, int target) {
        // BRUTE FORCE O(n*m)
        // for(int i=0;i<mat.length;i++) {
        //     for(int j=0;j<mat[0].length;j++) {
        //         if(mat[i][j] == target) {
        //             return true;
        //         }
        //     }
        // }
        // return false;



        // Better BinarySearch O(n*logm)
        // boolean isPresent = false;
        // for(int i=0;i<mat.length;i++) {
        //     isPresent = binarySearch(mat[i], target);
        //     if(isPresent) {
        //         return true;
        //     }
        // }

        // return isPresent;


        // Optimal O(n+m)
        int row = 0;
        int col = mat[0].length - 1;

        while(row < mat.length && col >= 0) {
            if(mat[row][col] == target) {
                return true;
            } else if(mat[row][col] > target) {
                col--;
            } else {
                row++;
            }
        } 

        return false;
    }
    void main() {
        int[][] mat = {
            {1, 4, 7, 11, 15},
            {2, 5, 8, 12, 19},
            {3, 6, 9, 16, 22},
            {10, 13, 14, 17, 24},
            {18, 21, 23, 26, 30}
        };

        int target = 5;

        boolean isPresent = searchMatrix(mat, target);
        IO.print("Is Target present: " + (isPresent ? "Yes" : "No"));
    }
}
