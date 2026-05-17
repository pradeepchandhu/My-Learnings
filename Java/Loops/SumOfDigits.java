public class SumOfDigits {

    public static void sum(int n) {

        int sum = 0;

        while (n > 0) {

            int digit = n % 10;

            sum += digit;

            n = n / 10;
        }

        System.out.println("Sum of Digits = " + sum);
    }
}