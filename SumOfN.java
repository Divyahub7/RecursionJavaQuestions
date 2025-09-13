/*
 * Sum of Natural Numbers
 * Write a recursive method to calculate the sum of the first n natural numbers.
 * Example: sum(5) = 5 + 4 + 3 + 2 + 1 = 15.
 */

public class SumOfN {
    public static int sumUsingRecursion(int n) {
        if (n <= 1) {
            return 1;
        }
        return n + sumUsingRecursion(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        int sum = sumUsingRecursion(n);
        System.out.println("sum  : " + sum);
    }
}