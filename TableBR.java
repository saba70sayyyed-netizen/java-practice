//P54 - Multiplication table using BufferedReader
//Steps: 1) read number with BufferedReader 2) loop 1 to 10 3) print n x i.
//File: TableBR.java
import java.io.*;

public class TableBR {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        for (int i = 1; i <= 10; i++)
            System.out.println(n + " x " + i + " = " + (n * i));
    }
}
