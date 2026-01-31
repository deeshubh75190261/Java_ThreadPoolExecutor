package com.credentek.fantailp.thread;

public class CustomTask implements Runnable {

    private String taskName;

    public CustomTask(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        System.out.println("Executing task: " + taskName + " on thread: " + Thread.currentThread().getName());
        // Your custom task logic goes here
    }
}
