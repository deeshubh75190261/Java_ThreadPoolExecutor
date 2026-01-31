package com.credentek.fantailp.listen;

import java.io.IOException;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.service.MyService;


@Component
public class FileListener implements ApplicationListener<ContextRefreshedEvent> {

	@Autowired
	private MyService myService;
    
    
    static Logger log = LogManager.getLogger(FileListener.class);

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {

		try {
			log.info("Main Method for Manager Started !!!"); 
			try {
				new java.io.File( "." ).getCanonicalPath();
			} catch (IOException e) {
				log.error("Exception :: ",e);
			}	

			

	    	System.out.println("New Request arrived at "+ new Date());
	    	for(int i=0; i< 50; i++) {
	    		myService.performAsyncTask(i);
	    	}
	    	log.info("Main Method for Manager Ended !!!"); 
	    
		}
		catch(Exception e){
			log.info("Main Method for Exception !!!"+e); 	
		}
    }



}