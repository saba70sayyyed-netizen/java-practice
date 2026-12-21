//P36 - MyNumber with command line argument
//Steps: 1) private int n 2) default constructor n = 0, another sets n 3) four test methods 4) pass value in args. Run: java MyNumberDemo 7
//File: MyNumberDemo.java
class MyNumber {
    private int n;

    MyNumber() {
        n = 0;
    }

    MyNumber(int n) {
        this.n = n;
    }

    boolean isNegative() {
        return n < 0;
    }

    boolean isPositive() {
        return n > 0;
    }

    boolean isOdd() {
        return n % 2 != 0;
    }

    boolean isEven() {
        return n % 2 == 0;
    }
}

public class MyNumberDemo {
    public static void main(String[] args) {
        MyNumber m = new MyNumber(Integer.parseInt(args[0]));
        System.out.println("Negative " + m.isNegative());
        System.out.println("Positive " + m.isPositive());
        System.out.println("Odd " + m.isOdd());
        System.out.println("Even " + m.isEven());
    }
}
