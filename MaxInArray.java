/*
Find Maximum Element in Array
Using recursion, find the maximum element of an integer array.
*/

public class MaxInArray {
    public static int max(int arr[], int n, int maxi) {
        if (n < 0) {
            return maxi;
        }
        if (arr[n] > maxi) {
            maxi = arr[n];
        }
        return max(arr, n - 1, maxi);
    }

    public static void main(String[] args) {
        int size = 7;
        int arr[] = { 1, 5, 6, 3, 2, 14, 0 };
        int result = max(arr, size - 1, arr[0]);
        System.out.println(result);
    }
}
