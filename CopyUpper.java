//P32 - Copy a file into another in upper case
//Steps: 1) read source file line by line 2) toUpperCase() 3) write to the new file. Create the source file first.
//File: CopyUpper.java
import java.io.*;
import java.util.*;

public class CopyUpper {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new FileReader(sc.next()));
        PrintWriter pw = new PrintWriter(sc.next());
        String line;
        while ((line = br.readLine()) != null)
            pw.println(line.toUpperCase());
        br.close();
        pw.close();
        System.out.println("Copied");
    }
}
