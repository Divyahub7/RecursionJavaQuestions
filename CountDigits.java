/*
Count Digits of a Number
Write a recursive method to count the number of digits in an integer.
Example: countDigits(12345) = 5. 
*/

public class CountDigits {
    public static int noOfDigits(int num, int count) {
        if (num <= 0) {
            return count;
        }
        count++;
        return noOfDigits(num / 10, count);
    }

    public static void main(String[] args) {
        int num = 12345;
        int digits = noOfDigits(num, 0);
        System.out.println(digits);
    }
}
