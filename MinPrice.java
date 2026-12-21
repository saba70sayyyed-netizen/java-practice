//P51 - Product with minimum price
//Steps: 1) class Product 2) array of 5 3) keep the index of the smallest price 4) print that name.
//File: MinPrice.java
import java.util.*;

class Product {
    int id;
    String name;
    double price;
}

public class MinPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] p = new Product[5];
        int min = 0;
        for (int i = 0; i < 5; i++) {
            p[i] = new Product();
            p[i].id = sc.nextInt();
            p[i].name = sc.next();
            p[i].price = sc.nextDouble();
            if (p[i].price < p[min].price)
                min = i;
        }
        System.out.println("Minimum price: " + p[min].name);
    }
}
