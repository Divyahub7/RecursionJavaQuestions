/*
Power of a Number
Write a recursive method to compute x^n (x raised to the power n).
Example: pow(2, 3) = 8.
*/

public class PowerOfN {
    public static int power(int base, int n) {
        if (n <= 0) {
            return 1;
        }
        return base * power(base, n - 1);
    }

    public static void main(String[] args) {
        int base = 2;
        int n = 3;
        int result = power(base, n);
        System.out.println(result);
    }
}
