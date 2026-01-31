package com.credentek.fantailp.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.service.CustomService;
import com.credentek.fantailp.service.MyService;

@RestController
@RequestMapping("/api")
public class MyController {

    private final MyService myService;

    public MyController(MyService myService) {
        this.myService = myService;
    }
    
    @Autowired
    CustomService customService;

    @GetMapping("/async_task")
    public String triggerAsyncTask() {
    	System.out.println("New Request arrived at "+ new Date());
    	for(int i=0; i< 50; i++) {
    		myService.performAsyncTask(i);
    	}
        return "Async task triggered. Check the console for logs.";
    }
    
    @GetMapping("/custom_thread")
    public String triggerCustomTask() {
    	for(int i=0; i< 500; i++)
    		customService.executeCustomTask("task"+i);
        return "Custom task triggered. Check the console for logs.";
    }
}
