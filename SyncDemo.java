//P48 - Synchronization example
//Steps: 1) Counter with a synchronized increment() 2) two threads each add 1000 times 3) join() both 4) print count (always 2000).
//File: SyncDemo.java
class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

class CounterThread extends Thread {
    Counter c;

    CounterThread(Counter c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++)
            c.increment();
    }
}

public class SyncDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        CounterThread t1 = new CounterThread(c);
        CounterThread t2 = new CounterThread(c);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Count = " + c.count);
    }
}
