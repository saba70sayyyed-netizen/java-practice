//P2 - Class Book, array of 5 objects
//Steps: 1) class Book with 3 variables 2) array of 5 books 3) read in a loop 4) print in a loop.
//File: BookDemo.java
import java.util.*;

class Book {
    int id;
    String name;
    double price;
}

public class BookDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        Book[] b = new Book[5];
        for (int i = 0; i < 5; i++) {
            b[i] = new Book();
            b[i].id = sc.nextInt();
          b[i].name = sc.next();
            b[i].price = sc.nextDouble();
        }
        for (int i = 0; i < 5; i++)
            System.out.println(b[i].id + " " + b[i].name + " " + b[i].price);
    }
}

