package com.example.batch_project;

import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class BatchProjectApplication {

	public static void main(String[] args) throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
		ConfigurableApplicationContext context = SpringApplication.run(BatchProjectApplication.class, args);

		// Récupère les beans
		JobLauncher jobLauncher = context.getBean(JobLauncher.class);
		Job job = context.getBean("spectatorJob", Job.class);

		// Paramètres uniques
		JobParameters params = new JobParametersBuilder()
				.addLong("time", System.currentTimeMillis())
				.toJobParameters();

		// Lancer le batch
		jobLauncher.run(job, params);
	}

}