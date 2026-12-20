//P24 - Customers sorted by bill amount
//Steps: 1) class Customer 2) array of n customers 3) bubble sort on billAmount 4) print.
//File: CustomerSort.java
import java.util.*;

class Customer {
    int cid;
    String cname;
    double billAmount;
}

public class CustomerSort {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Customer[] c = new Customer[n];
        for (int i = 0; i < n; i++) {
            c[i] = new Customer();
            c[i].cid = sc.nextInt();
            c[i].cname = sc.next();
            c[i].billAmount = sc.nextDouble();
        }
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - 1 - i; j++)
                if (c[j].billAmount > c[j + 1].billAmount) {
                    Customer t = c[j];
                    c[j] = c[j + 1];
                    c[j + 1] = t;
                }
        for (int i = 0; i < n; i++)
            System.out.println(c[i].cid + " " + c[i].cname + " " + c[i].billAmount);
    }
}
