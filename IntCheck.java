//P47 - Interface named Integer with check()
//Steps: 1) interface Integer with check() 2) class Num implements it 3) check positive or negative. Use Scanner nextInt (not Integer.parseInt). Keep this file in its own folder.
//File: IntCheck.java
import java.util.*;

interface Integer {
    void check();
}

class Num implements Integer {
    int n;

    Num(int n) {
        this.n = n;
    }

    public void check() {
        if (n > 0)
            System.out.println("Positive");
        else if (n < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
}

public class IntCheck {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        new Num(sc.nextInt()).check();
    }
}
