//P16 - User defined exception for wrong password
//Steps: 1) class IncorrectPasswordException extends Exception 2) read username and password 3) if not same, throw it 4) catch and print message.
//File: LoginDemo.java
import java.util.*;

class IncorrectPasswordException extends Exception {
    IncorrectPasswordException(String msg) {
        super(msg);
    }
}

public class LoginDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        String user = sc.next();
        String pass = sc.next();
        try {
            if (!user.equals(pass))
                throw new IncorrectPasswordException("Incorrect Password Exception.");
            System.out.println("Login successful");
        } catch (IncorrectPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}
