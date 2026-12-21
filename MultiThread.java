//P55 - Multiple threads execution
//Steps: 1) class extends Thread 2) run() prints name and a count with sleep 3) create 3 threads and start() them.
//File: MultiThread.java
class MyThread extends Thread {
    MyThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultiThread {
    public static void main(String[] args) {
        new MyThread("Thread-A").start();
        new MyThread("Thread-B").start();
        new MyThread("Thread-C").start();
    }
}
