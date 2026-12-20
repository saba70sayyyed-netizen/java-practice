//P11 - CricketPlayer with static avg() and sortPlayer()
//Steps: 1) class with name, innings, notOut, runs, batAvg 2) static avg() = runs / (innings - notOut) inside try-catch 3) static sortPlayer() bubble sort by average 4) print sorted.
//File: CricketDemo.java
import java.util.*;

class CricketPlayer {
    String name;
    int innings, notOut, runs;
    double batAvg;

    static void avg(CricketPlayer p) {
        try {
            if (p.innings == p.notOut)
                throw new ArithmeticException("innings equals not out");
            p.batAvg = (double) p.runs / (p.innings - p.notOut);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
            p.batAvg = 0;
        }
    }

    static void sortPlayer(CricketPlayer[] x) {
        for (int i = 0; i < x.length - 1; i++)
            for (int j = 0; j < x.length - 1 - i; j++)
                if (x[j].batAvg > x[j + 1].batAvg) {
                    CricketPlayer t = x[j];
                    x[j] = x[j + 1];
                    x[j + 1] = t;
                }
    }
}

public class CricketDemo {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        CricketPlayer[] p = new CricketPlayer[n];
        for (int i = 0; i < n; i++) {
            p[i] = new CricketPlayer();
            p[i].name = sc.next();
            p[i].innings = sc.nextInt();
            p[i].notOut = sc.nextInt();
            p[i].runs = sc.nextInt();
            CricketPlayer.avg(p[i]);
        }
        CricketPlayer.sortPlayer(p);
        for (int i = 0; i < n; i++)
            System.out.println(p[i].name + " " + p[i].runs + " " + p[i].batAvg);
    }
}
