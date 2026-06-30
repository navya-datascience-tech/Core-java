package com.tnsif.lambdaexpression;

public class Main {

    public static void main(String[] args) {

        TaskScheduler scheduler = new TaskScheduler();

        // Task 1 - Every 2 seconds
        scheduler.scheduleTask(() -> {
            System.out.println("Task 1: Reading Emails");
        }, 2);

        // Task 2 - Every 4 seconds
        scheduler.scheduleTask(() -> {
            System.out.println("Task 2: Backup Completed");
        }, 4);

        // Task 3 - Every 6 seconds
        scheduler.scheduleTask(() -> {
            System.out.println("Task 3: Sending Notifications");
        }, 6);

        System.out.println("Task Scheduler Started...");
    }
}