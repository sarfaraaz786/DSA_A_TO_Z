// GFG
public class Nth_Root_Of_M {
    static long NthRoot(int a, int b, int m) {
        long fact = 1;
        for(int i=1;i<=b;i++) {
            fact = fact * a;

            if(fact > m) {
                return m + 1L;
            }
        }

        return fact;
    }
    static int nthRoot(int n,int m) {
        // BRUTE FORCE TC = O(n * m)
        // for(int i=0;i<m;i++) {
        //     int ans = 1;
        //     for(int j=1;j<=n;j++) {
        //         ans = ans * i;
        //     }

        //     if(ans == m) {
        //         return i;
        //     }

        //     if(ans > m) {
        //         break;
        //     } 
        // }
        // return -1;

        // BINARY SEARCH TC = (n * logm)
        int low = 0;
        int high = m;

        while(low <= high) {
            int mid = low + (high - low)/2;
            long ans = NthRoot(mid,n,m);

            if(ans == m) {
                return mid;
            } else if(ans > m) {
                high = mid - 1;
            } else low = mid + 1;
        }

        return -1;
    }
    public static void main(String[] args) {
        int n = 4;
        int m = 16;

        int ans = nthRoot(n,m);
        IO.print(n + "th Root of " + m +" is: " + ans);
    }
}
