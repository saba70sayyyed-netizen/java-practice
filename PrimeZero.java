//P37 - Zero exception, otherwise check prime
//Steps: 1) class ZeroException extends Exception 2) if number is 0 throw it 3) else test prime 4) catch and print message.
//File: PrimeZero.java
import java.util.*;

class ZeroException extends Exception {
    ZeroException(String msg) {
        super(msg);
    }
}

public class PrimeZero {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        try {
            if (n == 0)
                throw new ZeroException("Number is 0");
            boolean prime = n > 1;
            for (int i = 2; i * i <= n; i++)
                if (n % i == 0)
                    prime = false;
            if (prime)
                System.out.println("Prime");
            else
                System.out.println("Not prime");
        } catch (ZeroException e) {
            System.out.println(e.getMessage());
        }
    }
}
