
public class Factorial_Of_Given_Number {
    long fact(int n, long i) {
        if(n == 0) return 1;
        if(i == n) return i;

        i *= fact(n,i+1);
        return i;
    }
    long factorial(int n) {
        // 1st 
        // if(n==0) return 1;
        // long fact = n * factorial(n-1);
        // return fact;

        // 2nd 
        return fact(n,1);
    }
    void main() {
        int n = 9;

        long ans = factorial(n);
        IO.print(ans);
    }    
}
