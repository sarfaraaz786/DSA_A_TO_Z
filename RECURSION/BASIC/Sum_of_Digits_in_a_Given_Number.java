// TUF
// Time: (O(log N)) approximately.
// Space: (O(log N)) for recursive call stack.
public class Sum_of_Digits_in_a_Given_Number {
    int add(int num) {
        if(num == 0) return 0;
        int result = (num % 10) + add(num/10);
        return result;
    }
    int addDigits(int num) {
        if(num < 10) return num;
        return addDigits(add(num));
    }
    void main() {
        int num = 6234;

        int result = addDigits(num);
        IO.print("result: " + result);
    }
}
