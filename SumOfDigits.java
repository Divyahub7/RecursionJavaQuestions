/*
Sum of Digits of a Number
Write a recursive method to find the sum of digits of an integer.
Example: sumDigits(123) = 6.
*/

public class SumOfDigits {
    public static int sumOfDigits(int n, int sum) {
        if (n <= 0) {
            return sum;
        }
        sum += n % 10;
        return sumOfDigits(n / 10, sum);
    }

    public static void main(String[] args) {
        int num = 123;
        int result = sumOfDigits(num, 0);
        System.out.println(result);
    }
}
