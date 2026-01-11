package com.st.thread.wait;
class WaiterThread extends Thread{
    private final Object lock;

    public WaiterThread(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run() {
        synchronized (lock) {
            try {
                System.out.println("Waiter placed the Order waiting");
                lock.wait();
                System.out.println("Waiter Food is ready, Delivering the Customer");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}

class ChefThread extends Thread {
    private final Object lock;

    public ChefThread(Object lock) {
        this.lock = lock;
    }

    @Override
    public void run() {
        try {
            synchronized (lock) {
                Thread.sleep(2000);
                System.out.println("ChefThread: Food is ready , notifyig the waiter");
                lock.notify();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

public class RestaurantSimulation {
    public static void main(String[] args) {
        Object lock = new Object();

        Thread waiterThread = new WaiterThread(lock);
        Thread chefThread = new ChefThread(lock);

        waiterThread.start();
        chefThread.start();

    }
}