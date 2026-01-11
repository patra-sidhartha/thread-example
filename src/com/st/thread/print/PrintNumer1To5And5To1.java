package com.st.thread.print;

public class PrintNumer1To5And5To1 {
    public void printAsc() throws  InterruptedException{
        for(int i=1; i<=5; i++) {
            System.out.println(i);
            Thread.sleep(100);
        }
    }

    public void printDesc() throws  InterruptedException{
        for(int i=5; i>0; i--) {
            System.out.println(i);
//            Thread.sleep(100);
        }
    }

    public static void main(String[] args) throws InterruptedException{
        PrintNumer1To5And5To1 print = new PrintNumer1To5And5To1();
        Thread t1 = new Thread(() -> {
            try {
                print.printAsc();
            } catch (InterruptedException exe) {
                System.out.println("Exception in thread: " + Thread.currentThread().getName());
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                print.printDesc();
            } catch (InterruptedException exe) {
                System.out.println("Exception in thread: " + Thread.currentThread().getName());
            }
        });

        t1.start();
        t1.join();
        t2.start();
    }
}
