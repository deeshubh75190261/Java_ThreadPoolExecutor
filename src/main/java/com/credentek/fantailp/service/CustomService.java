package com.credentek.fantailp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.thread.CustomTask;

import java.util.concurrent.Executor;

@Service
public class CustomService {

    @Autowired
    private Executor customThreadPoolTaskExecutor;

    @Async("customThreadPoolTaskExecutor")
    public void executeCustomTask(String taskName) {
        customThreadPoolTaskExecutor.execute(new CustomTask(taskName));
    }
}
