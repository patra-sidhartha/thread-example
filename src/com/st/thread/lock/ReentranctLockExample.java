package com.st.thread.lock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class ReentranctLockExample {
    private int counter;

    private final ReentrantLock lock = new ReentrantLock();

    public int getCounter() {
        return counter;
    }

    public void increment() {
        System.out.println(Thread.currentThread().getName() + " Inside increment");
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " acquire lock");
            counter++;
            System.out.println(Thread.currentThread().getName() + " After counter increment: " + counter);
        } finally {
            System.out.println(Thread.currentThread().getName() + " Releasing the lock");
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentranctLockExample example = new ReentranctLockExample();

        ExecutorService service = Executors.newFixedThreadPool(5);

        for(int i= 0; i<5; i++) {
            service.submit(example::increment);
        }
        service.shutdown();;
    }
}
