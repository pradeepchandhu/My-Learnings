public class PalindromeNumber {

    public static void check(int n) {

        int original = n;
        int rev = 0;

        while (n > 0) {

            int digit = n % 10;

            rev = rev * 10 + digit;

            n = n / 10;
        }

        if (original == rev) {
            System.out.println(original + " is Palindrome");
        } else {
            System.out.println(original + " is Not Palindrome");
        }
    }
}