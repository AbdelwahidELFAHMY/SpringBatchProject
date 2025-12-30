package com.example.batch_project;

import org.springframework.batch.core.*;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
@EnableBatchProcessing
public class BatchProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(BatchProjectApplication.class, args);
	}
	@Bean
	public CommandLineRunner runSpectatorJob(JobLauncher jobLauncher, Job spectatorJob) {
		return args -> {
			try {
				// Création de paramètres uniques pour chaque exécution
				JobParameters jobParameters = new JobParametersBuilder()
						.addString("jobName", "spectatorJob")
						.addString("runDate", LocalDateTime.now().toString())
						.toJobParameters();

				// Lancement du job
				JobExecution execution = jobLauncher.run(spectatorJob, jobParameters);



			} catch (Exception e) {
				throw e;
			}
		};
	}
}