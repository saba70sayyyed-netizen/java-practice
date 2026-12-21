//P42 - Reverse a number using command line
//Steps: 1) number from args 2) last digit = n % 10 3) rev = rev * 10 + digit 4) n = n / 10 until 0. Run: java ReverseNumber 1234
//File: ReverseNumber.java
public class ReverseNumber {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int rev = 0;
        while (n != 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        System.out.println("Reversed = " + rev);
    }
}
