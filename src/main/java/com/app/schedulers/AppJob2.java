package com.app.schedulers;

import java.util.Date;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public class AppJob2 implements Job {
	@Override
	public void execute(JobExecutionContext context) throws JobExecutionException {
		System.out.println("From AppJob2 class: Timestamp: "+new Date()+", ThreadName: "+Thread.currentThread().getName());
	}
}
