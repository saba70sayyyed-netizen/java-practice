//P50 - Sum of array and ascending order
//Steps: 1) read n numbers into an array 2) add to sum 3) Arrays.sort 4) print.
//File: ArraySum.java
import java.util.*;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];
        }
        System.out.println("Sum = " + sum);
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
    }
}
