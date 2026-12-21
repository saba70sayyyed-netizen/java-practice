//P45 - Fibonacci series
//Steps: 1) a = 0, b = 1 2) print a 3) c = a + b, a = b, b = c 4) repeat n times.
//File: FibDemo.java
import java.util.*;

public class FibDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }
}
