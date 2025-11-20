package com.jv.concurrency.basic;

public class ThreadDemo {

    static class MyWorker extends Thread {
        @Override
        public void run() {
            System.out.println("MyWorker running in " +
                    Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        System.out.println("Main starting in " + Thread.currentThread().getName());
        Thread t = new MyWorker();
        t.start();
        System.out.println("Main finished");
    }
}
