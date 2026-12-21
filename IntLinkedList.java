//P49 - LinkedList of integers: add first, delete last, size
//Steps: 1) LinkedList of Integer 2) addFirst 3) removeLast 4) size().
//File: IntLinkedList.java
import java.util.*;

public class IntLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(sc.nextInt());
        System.out.println(list);
        list.removeLast();
        System.out.println(list);
        System.out.println("Size = " + list.size());
    }
}
