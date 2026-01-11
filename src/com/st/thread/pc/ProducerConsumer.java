package com.st.thread.pc;

import java.util.LinkedList;
import java.util.List;

public class ProducerConsumer {
    List<Integer> list = new LinkedList<>();
    int bufferSize = 5;

    public void produce() throws InterruptedException {
        int value =0;
        while(true) {
            synchronized (this) {
                if(list.size() == bufferSize) {
                    System.out.println("Inside Produce Waitting ....");
                    wait();
                }
                list.add(value++);
                Thread.sleep(1000);
                notify();
            }
        }
    }

    public void consume() throws InterruptedException {
        while (true) {
            synchronized (this) {
                if(list.size() == 0) {
                    System.out.println("Inside Consume waiting");
                    wait();
                }
                System.out.println(list.removeFirst());
                Thread.sleep(1000);
                notify();
            }
        }
    }

    public static void main(String[] args) throws  InterruptedException{
        ProducerConsumer pc = new ProducerConsumer();

        Thread t1 = new Thread(() -> {
            try {
                pc.produce();
            } catch (InterruptedException ex) {
                System.out.println("Exception  for Thread:" + ex.getMessage());
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException ex) {
                System.out.println("Exception  for Thread:" + ex.getMessage());
            }
        });

        t1.start();
        t2.start();
    }
}
