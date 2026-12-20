//P13 - Display file contents in reverse
//Steps: 1) read file line by line into a StringBuilder 2) reverse() 3) print. Create a.txt first.
//File: FileReverse.java
import java.io.*;
import java.util.*;

public class FileReverse {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new FileReader(sc.next()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null)
            sb.append(line).append(" ");
        br.close();
        System.out.println(sb.reverse());
    }
}
