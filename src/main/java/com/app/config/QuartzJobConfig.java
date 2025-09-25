package com.app.config;

import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.app.schedulers.AppJob1;
import com.app.schedulers.AppJob2;
import com.app.schedulers.AppJob3;
import com.app.schedulers.AppJob4;

@Configuration
@ConditionalOnProperty(name = "application.execute.jobs", havingValue = "true")
public class QuartzJobConfig {
	
	@Bean
	public JobDetail jobDetail1() {
		JobDetail jobDetail = JobBuilder.newJob(AppJob1.class)
				.withIdentity("jobDetail1", "group1")
				.storeDurably()
				.build();
		
		return jobDetail;
	}
	
	@Bean
	public Trigger trigger1(JobDetail jobDetail1) {
		Trigger trigger = TriggerBuilder.newTrigger()
				.forJob(jobDetail1)
				.withSchedule(CronScheduleBuilder.cronSchedule("*/12 * * * * ?"))
				.withIdentity("trigger1", "group1")
				.build();
		
		return trigger;
	}
	
	@Bean
	public JobDetail jobDetail2() {
		JobDetail jobDetail = JobBuilder.newJob(AppJob2.class)
				.withIdentity("jobDetail2", "group1")
				.storeDurably()
				.build();
		
		return jobDetail;
	}
	
	@Bean
	public Trigger trigger2(JobDetail jobDetail2) {
		Trigger trigger = TriggerBuilder.newTrigger()
				.forJob(jobDetail2)
				.withSchedule(CronScheduleBuilder.cronSchedule("*/15 * * * * ? 2025"))
				.withIdentity("trigger2", "group1")
				.build();
		
		return trigger;
	}
	
	@Bean
	public JobDetail jobDetail3() {
		JobDetail jobDetail = JobBuilder.newJob(AppJob3.class)
				.withIdentity("jobDetail3", "group1")
				.storeDurably()
				.build();
		
		return jobDetail;
	}
	
	@Bean
	public Trigger trigger3(JobDetail jobDetail3) {
		Trigger trigger = TriggerBuilder.newTrigger()
				.forJob(jobDetail3)
				.withSchedule(CronScheduleBuilder.cronSchedule("*/17 * * ? * * 2025"))
				.withIdentity("trigger3", "group1")
				.build();
		
		return trigger;
	}
	
	@Bean
	public JobDetail jobDetail4() {
		JobDetail jobDetail = JobBuilder.newJob(AppJob4.class)
				.withIdentity("jobDetail4", "group1")
				.storeDurably()
				.build();
		
		return jobDetail;
	}
	
	@Bean
	public Trigger trigger4(JobDetail jobDetail4) {
		Trigger trigger = TriggerBuilder.newTrigger()
				.forJob(jobDetail4)
				.withSchedule(CronScheduleBuilder.cronSchedule("20,45 * * ? * * 2025"))
				.withIdentity("trigger4", "group1")
				.build();
		
		return trigger;
	}
}
