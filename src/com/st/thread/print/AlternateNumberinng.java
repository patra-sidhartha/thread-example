package com.st.thread.print;

public class AlternateNumberinng {
    private final Object lock = new Object();
    private boolean isAscendingTurn = true;

    private void print() {
        // Ascending
        Thread t1 = new Thread(() -> {
            for(int i=1; i<=5; i++) {
                synchronized (lock) {
                    while (!isAscendingTurn) {
                       try {  lock.wait(); } catch (InterruptedException ex) { }
                    }
                    System.out.println("T1 Ascending: " + i);
                    isAscendingTurn = false;
                    lock.notify();
                }
            }
        });

        // Descending
        Thread t2 = new Thread(() -> {
            for(int i=5; i>=1; i--) {
                synchronized (lock) {
                    while (isAscendingTurn) {
                        try {  lock.wait(); } catch (InterruptedException ex) { }
                    }
                    System.out.println("T1 Descending: " + i);
                    isAscendingTurn = true;
                    lock.notify();
                }
            }
        });
        t1.start();
        t2.start();
    }

    public static void main(String[] args) {
        new AlternateNumberinng().print();
    }

}
