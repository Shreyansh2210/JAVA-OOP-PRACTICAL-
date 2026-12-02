package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // Step 1: one shared register
        DaySales sales = new DaySales();

        // Step 2: two counters in an array of type Counter
        Counter[] counters = new Counter[2];
        counters[0] = new DineInCounter(new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, sales);
        counters[1] = new OnlineCounter(new String[]{"Soup", "Pasta", "Burger", "Pizza"}, sales);

        // Step 3: make a thread for each counter (named after the counter) and start it
        Thread[] threads = new Thread[2];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        // Step 4: wait for both threads to finish
        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        // Summary
        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Counter c : counters) {
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), "
                    + c.getRejected() + " rejected, Rs. " + c.getAmount());
            totalRejected = totalRejected + c.getRejected();
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
