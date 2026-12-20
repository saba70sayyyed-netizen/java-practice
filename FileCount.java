//P18 - Count characters, lines and words of a file
//Steps: 1) read file line by line 2) lines++ 3) add line length to chars 4) words = pieces after split by space.
//File: FileCount.java
import java.io.*;
import java.util.*;

public class FileCount {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new FileReader(sc.next()));
        int lines = 0, words = 0, chars = 0;
        String line;
        while ((line = br.readLine()) != null) {
            lines++;
            chars += line.length();
            if (!line.trim().isEmpty())
                words += line.trim().split(" +").length;
        }
        br.close();
        System.out.println("Characters = " + chars);
        System.out.println("Lines = " + lines);
        System.out.println("Words = " + words);
    }
}
