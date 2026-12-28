// LEETCODE: 50
public class Pow {
    double calculate(double x, long power) {
        if(power == 0) return 1.0;

        double ans = calculate(x, power/2);
        if(power % 2 == 0) {
            return ans * ans;
        } else {
            return ans * ans * x;
        }
    }
    double myPow(double x, int n) {
        long power = n;
        if(power < 0) {
            return 1.0 / calculate(x, -power);
        }

        return calculate(x,power);
    }
    void main() {
        double x = 2.0000;
        int n = 10;

        double ans = myPow(x,n);
        IO.print(ans);
    }
}
