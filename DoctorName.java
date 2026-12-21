//P38 - Doctor name validation
//Steps: 1) class InvalidNameException 2) check each character is a letter or space 3) if not, throw 4) else display name.
//File: DoctorName.java
import java.util.*;

class InvalidNameException extends Exception {
    InvalidNameException(String msg) {
        super(msg);
    }
}

public class DoctorName {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        try {
            for (int i = 0; i < name.length(); i++) {
                char c = name.charAt(i);
                if (!Character.isLetter(c) && c != ' ')
                    throw new InvalidNameException("Name is Invalid");
            }
            System.out.println("Doctor name: " + name);
        } catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }
    }
}
