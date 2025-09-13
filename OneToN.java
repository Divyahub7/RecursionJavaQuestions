/*
Print Numbers in Ascending Order
Write a recursive method to print numbers from 1 to n.
Example: for n=5, output: 1 2 3 4 5. 
*/

public class OneToN {
    public static void print1ToN(int n) {
        if (n <= 0) {
            return;
        }
        print1ToN(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        int n = 5;
        print1ToN(n);
    }
}
