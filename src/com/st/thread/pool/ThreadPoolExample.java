package com.st.thread.pool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class WorkerThread extends  Thread {
     private final  int taskId;

    WorkerThread(int taskId) {
        this.taskId  = taskId;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " Executing Task Id: " + taskId);
        try {
            Thread.sleep(2000); // simulate the behaviour
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
public class ThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for(int i=0; i<5; i++) {
            executorService.submit(new WorkerThread(i));
        }
        executorService.shutdown();
    }
}
