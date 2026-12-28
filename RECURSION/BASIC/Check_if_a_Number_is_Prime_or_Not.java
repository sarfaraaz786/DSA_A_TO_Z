public class Check_if_a_Number_is_Prime_or_Not {
    boolean isPrime(int n, int i) {
        if(n <= 1) return false;
        if(i*i > n) return true;

        if(n % i == 0) return false;
        else return isPrime(n, i+1);

    }
   void main() {
        int n = 5069963;
        boolean ans = isPrime(n,2);
        IO.print(ans);
   } 
}
