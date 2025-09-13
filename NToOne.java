/*
Print Numbers in Descending Order
Write a recursive method to print numbers from n to 1.
Example: for n=5, output: 5 4 3 2 1. 
*/

public class NToOne {
    public static void NtoOne(int n) {
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        NtoOne(n - 1);
    }

    public static void main(String[] args) {
        NtoOne(5);
    }
}
