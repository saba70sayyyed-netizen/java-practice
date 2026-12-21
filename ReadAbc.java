//P41 - Read abc.txt and show in uppercase
//Steps: 1) open abc.txt 2) read each line 3) print line.toUpperCase(). Create abc.txt first.
//File: ReadAbc.java
import java.io.*;

public class ReadAbc {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("abc.txt"));
        String line;
        while ((line = br.readLine()) != null)
            System.out.println(line.toUpperCase());
        br.close();
    }
}

