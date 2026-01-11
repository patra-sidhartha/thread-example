package com.st.thread.pc;

import java.util.Random;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class Producer implements  Runnable{
    private final BlockingQueue<Integer> queue;
    private final Random random = new Random();

    public Producer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }


    @Override
    public void run() {
        try {
            for(int i=0; i<10; i++) {
                queue.put(i);
                System.out.println("Produced: " + i);
                Thread.sleep(random.nextInt(1000));
            }
        } catch (InterruptedException ex) {
            System.out.println("Exception in produce run: " + ex.getMessage());
        }
    }
}

class Consumer implements  Runnable{
    private final BlockingQueue<Integer> queue;
    private final Random random = new Random();

    public Consumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }


    @Override
    public void run() {
        try {
            while(true) {
                int value = queue.take();
                System.out.println("Consumed: " + value);
                Thread.sleep(random.nextInt(1000));
            }
        } catch (InterruptedException ex) {
            System.out.println("Exception in produce run: " + ex.getMessage());
        }
    }
}


public class PCUsingArrayBlockingQueue {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);

        Producer producer = new Producer(queue);
        Consumer consumer = new Consumer(queue);

         new Thread(producer).start();
        new Thread(consumer).start();

    }
}
