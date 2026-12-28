// LEETCODE: 1901
public class Find_Peak_Element_II {
    int findMaxRowIdx(int[][] mat, int col) {
        int row = -1;
        int maxEle = -1;
        for(int i=0;i<mat.length;i++) {
            if(maxEle < mat[i][col]) {
                maxEle = mat[i][col];
                row = i;
            }
        }
        
        return row;
    }
    int[] findPeakGrid(int[][] mat) {
        // Brute Force O(m*n)
        // for(int i=0;i<mat.length;i++) {
        //     for(int j=0;j<mat[0].length;j++) {
        //         int left = j-1 >= 0 ? mat[i][j-1] : -1;
        //         int right = j+1 < mat[0].length ? mat[i][j+1] : -1;
        //         int top = i-1 >= 0 ? mat[i-1][j] : -1;
        //         int bottom = i+1 < mat.length ? mat[i+1][j] : -1;

        //         if(mat[i][j] > left && mat[i][j] > right && mat[i][j] > top && mat[i][j] > bottom) {
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{-1,-1};

        // Optimal O(logn * m)
        int low = 0;
        int high = mat[0].length -1;
        
        while(low <= high) {
            int mid = low + (high - low)/2;
            int maxRowIdx = findMaxRowIdx(mat,mid);
            int left = mid - 1 >= 0 ? mat[maxRowIdx][mid - 1] : -1;
            int right = mid + 1 < mat[0].length ? mat[maxRowIdx][mid + 1] : -1;

            if(mat[maxRowIdx][mid] > left && mat[maxRowIdx][mid] > right) {
                return new int[]{maxRowIdx,mid};
            } else if(mat[maxRowIdx][mid] < left) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return new int []{-1,-1};
    }
    void main() {
        int[][] mat = {
            {10, 20, 15},
            {21, 30, 14},
            {7, 16, 32}
        };

        int[] peakEleIdx = findPeakGrid(mat);
        IO.print("peak Element in the Grid is : " + peakEleIdx[0] + "," + peakEleIdx[1]);
    }
}
