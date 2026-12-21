//P44 - Traffic signal using Runnable
//Steps: 1) class Signal implements Runnable 2) in run() print RED, YELLOW, GREEN 3) Thread.sleep between them 4) start with new Thread(…).
//File: TrafficDemo.java
class Signal implements Runnable {
    public void run() {
        String[] light = {"RED - Stop", "YELLOW - Ready", "GREEN - Go"};
        int[] sec = {2, 1, 2};
        try {
            for (int i = 0; i < 3; i++) {
                System.out.println(light[i]);
                Thread.sleep(sec[i] * 1000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class TrafficDemo {
    public static void main(String[] args) {
        Thread t = new Thread(new Signal());
        t.start();
    }
}
