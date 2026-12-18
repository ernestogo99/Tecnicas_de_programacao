package org.example.threads;

import java.util.ArrayList;
import java.util.List;

public class MyThread {

    private static final List<Integer> sharedList = new ArrayList<>();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 1 - Count: " + i);
                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 2 - Count: " + i);
                try {
                    Thread.sleep(1500); // Sleep for 1.5 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join(); // Wait for thread1 to finish
            thread2.join(); // Wait for thread2 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both threads have finished execution.");

        Runnable inc =()->{
            for(int i=0;i<100_000;i++){
              synchronized (sharedList){
                sharedList.add(i);
              }
            }
        };

        Runnable dec =()->{
            for(int i=100_000;i>=0;i--){
                synchronized (sharedList){
                    sharedList.add(i);
                }
            }
        };

        Runnable show= ()->{
            for(int i=0;i<250_000;i++){
                synchronized (sharedList){
                    System.out.println(sharedList);
                }
            }
        };

        new Thread(inc).start();
        new Thread(dec).start();
        new Thread(show).start();

    }
}
