package com.tnsif.lambdaexpression;

import java.util.Timer;
import java.util.TimerTask;

public class TaskScheduler {


	    public void scheduleTask(Task task, int interval) {

	        Timer timer = new Timer();

	        timer.scheduleAtFixedRate(new TimerTask() {

	            @Override
	            public void run() {
	                task.execute();
	            }

	        }, 0, interval * 1000);

	    }
}
	