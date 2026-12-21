//P39 - Store n customers in a file using DataOutputStream
//Steps: 1) DataOutputStream on a file 2) writeInt for id, writeUTF for words 3) read back with DataInputStream to check.
//File: CustomerFile.java
import java.io.*;
import java.util.*;

public class CustomerFile {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DataOutputStream out = new DataOutputStream(new FileOutputStream("customers.dat"));
        for (int i = 0; i < n; i++) {
            out.writeInt(sc.nextInt());
            out.writeUTF(sc.next());
            out.writeUTF(sc.next());
            out.writeUTF(sc.next());
        }
        out.close();
        DataInputStream in = new DataInputStream(new FileInputStream("customers.dat"));
        for (int i = 0; i < n; i++)
            System.out.println(in.readInt() + " " + in.readUTF() + " " + in.readUTF() + " " + in.readUTF());
        in.close();
    }
}
