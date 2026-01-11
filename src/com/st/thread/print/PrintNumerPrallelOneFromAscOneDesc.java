package com.st.thread.print;

// This Program will ot make sure the alternate number will print from two thread one after another
public class PrintNumerPrallelOneFromAscOneDesc {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for(int i=5; i>=1; i--) {
                System.out.println("Desc: " + i);
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i=1; i<=5; i++) {
                System.out.println("ASC: " + i);
            }
        });

        t1.start();
        t2.start();
    }
}
