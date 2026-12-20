//P10 - Positive or negative
//Steps: 1) read number 2) if > 0 positive 3) else if < 0 negative 4) else zero.
//File: PosNeg.java
import java.util.*;

public class PosNeg {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0)
            System.out.println("Positive");
        else if (n < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
}
