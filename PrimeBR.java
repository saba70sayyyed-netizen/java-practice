//P31 - Prime numbers up to N using BufferedReader
//Steps: 1) read n with BufferedReader 2) for each i from 2 to n, try dividing by 2 up to square root 3) if nothing divides, print i.
//File: PrimeBR.java
import java.io.*;

public class PrimeBR {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        for (int i = 2; i <= n; i++) {
            boolean prime = true;
            for (int j = 2; j * j <= i; j++)
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            if (prime)
                System.out.print(i + " ");
        }
        System.out.println();
    }
}
