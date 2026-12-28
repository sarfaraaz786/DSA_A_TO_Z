// GFG
public class Find_Row_With_Maximum_1_s {
    int rowWithMax1s(int[][] mat) {
        // Brute Force TC = O(n*m)
        // int maxCount = 0;
        // int row = -1;
        // for(int i=0;i<mat.length;i++) {
        //     int count = 0;
        //     for(int j=0;j<mat[0].length;j++) {
        //         if(mat[i][j] == 1) {
        //             count ++;
        //         }
        //     }

        //     if(count > maxCount) {
        //         maxCount = count;
        //         row = i;
        //     }
        // }

        // return row;

        // Optimal Binary Search TC = O(n*logm)
        int maxCount = 0;
        int row = -1;

        for(int i=0;i<mat.length;i++) {
            int count = 0;
            int low = 0;
            int high = mat[0].length -1;
            int lb = mat[0].length;
            while(low <= high) {
                int mid = low + (high - low)/2;
                // find lower bound of 1's
                if(mat[i][mid] >= 1) {
                    lb = mid;
                    high = mid - 1;
                } else low = mid + 1;
            }
            count = mat[0].length - lb;
            if(count > maxCount) {
                maxCount = count;
                row = i;
            }
        }

        return row;
    }
    void main() {
        int mat[][] = {
            {0,0,1,1},
            {0,1,1,1},
            {0,0,0,1}
        };

        int row_with_max_ones = rowWithMax1s(mat);
        IO.print("row with maximum 1's is : " + row_with_max_ones);
    }
}
