/*
Reverse a String
Write a recursive method to reverse a string.
Example: reverse("JAVA") = "AVAJ". 
*/

public class ReverseString {
    public static void reverseString(String str, StringBuilder res) {
        if (str == null || str.length() == 0) {
            return;
        }
        // reverseString(str.substring(1, 0), res);
        // res.append(str.charAt(0));
        res.append(str.substring(str.length() - 1));
        reverseString(str.substring(0, str.length() - 1), res);
    }

    public static void main(String[] args) {
        String str = "JAVA";
        StringBuilder res = new StringBuilder("");

        reverseString(str, res);
        System.out.println("original : " + str);
        System.out.println("Reverse : " + res.toString());
    }
}
