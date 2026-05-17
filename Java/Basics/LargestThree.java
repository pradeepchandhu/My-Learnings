public class LargestThree {

    public static void largest(int a, int b, int c) {

        if (a > b && a > c) {
            System.out.println(a + " is Largest");
        } else if (b > c) {
            System.out.println(b + " is Largest");
        } else {
            System.out.println(c + " is Largest");
        }
    }
}