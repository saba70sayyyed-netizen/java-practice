//P1 - Add two numbers (command line)
//Steps: 1) take numbers from args 2) convert text to int 3) add and print. Run: java AddCLI 10 20
//File: AddCLI.java
public class AddCLI {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println("Sum = " + (a + b));
    }
}


