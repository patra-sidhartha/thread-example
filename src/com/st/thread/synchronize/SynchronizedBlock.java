package com.st.thread.synchronize;

public class SynchronizedBlock {
    int counter;
    private final Object lock = new Object();

    public int getCounter() {
        return counter;
    }

    public void increment() {
        System.out.println("Inside increment: " + Thread.currentThread().getName());
        synchronized (lock) {
            System.out.println("Inside Synchronized block: " + Thread.currentThread().getName());
            counter++;
            System.out.println("Inside Synchronized block after counter increment:" + counter);
            System.out.println("End of Synchronized Block: " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        SynchronizedBlock sb = new SynchronizedBlock();
        int noOfThreads = 5;
        Thread []threads = new Thread[noOfThreads];

        for(int i=0; i< noOfThreads; i++) {
           threads[i] =  new Thread(() -> {
                sb.increment();;
            }, "Thread: - " + (i+1));
           threads[i].start();
        }

        for(int i=0; i< noOfThreads; i++) {
            try{
                threads[i].join();
            } catch (InterruptedException e) {

            }
        }
        System.out.println("The Final counter: " + sb.getCounter());
    }
}
