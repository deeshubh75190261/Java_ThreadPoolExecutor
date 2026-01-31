package com.credentek.fantailp.service;

import java.util.Random;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Async("threadPoolTaskExecutor")
    public void performAsyncTask(int i) {
        // Simulate an asynchronous task
        System.out.println("Task"+i+" Async task is being executed by thread: " + Thread.currentThread().getName());
        try {
        	Random rd = new Random();
        	rd.setSeed(i);
			Thread.sleep(Math.abs(rd.nextInt(3000)));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("Task"+i+" Async task is being completed by thread: " + Thread.currentThread().getName());
    }
}
