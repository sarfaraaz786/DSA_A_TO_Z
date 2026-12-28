public class Sum_Of_First_N_Numbers {
    int numberSum(int N, int i) {
        if(i == N) return i;
        i += numberSum(N,i+1);
        return i;
    }
    int NnumbersSum(int n) {
        // 1st
        // if(n==0) return 0;
        // int sum = n + NnumbersSum(n-1);
        // return sum;

        // 2nd
        return numberSum(n,0);
    }
    void main() {
        int n = 10;

        int ans = NnumbersSum(n);
        IO.print(ans);
    }    
}
