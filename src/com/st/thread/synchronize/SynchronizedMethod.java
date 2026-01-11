package com.st.thread.synchronize;

public class SynchronizedMethod {
    int counter = 0;

    public int getCounter() {
        return counter;
    }

    public synchronized void increment() {
        System.out.println("In Synchronized Method The Current Thread: " + Thread.currentThread().getName());
        counter++;
        System.out.println("In Synchronized Method The Increment count: " + counter);
    }

    public static void main(String[] args) {
        SynchronizedMethod sm = new SynchronizedMethod();
        int noOfThreads = 5;
        Thread []threads = new Thread[noOfThreads];

        for(int i=0; i< noOfThreads; i++) {
           threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    sm.increment();
                }
            }, "Thread:" + (i+1));

           threads[i].start();
        }

        for (int i=0; i<noOfThreads; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
