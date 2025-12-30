package com.example.batch_project.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/batch")
@RequiredArgsConstructor
public class SpectatorJobController {

    private final JobLauncher jobLauncher;
    private final Job spectatorJob;

    @GetMapping("/spectators/run_job")
    public ResponseEntity<Map<String, Object>> runSpectatorJob() {

        Map<String, Object> response = new HashMap<>();

        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("jobName", "spectatorJob")
                    .addString("runDate", LocalDateTime.now().toString())
                    .toJobParameters();

            JobExecution execution =
                    jobLauncher.run(spectatorJob, jobParameters);

            response.put("jobId", execution.getJobId());
            response.put("status", execution.getStatus().toString());
            response.put("startTime", execution.getStartTime());

            return ResponseEntity.ok(response);

        } catch (JobExecutionAlreadyRunningException e) {
            response.put("error", "Job is already running");
            return ResponseEntity.status(409).body(response);

        } catch (JobInstanceAlreadyCompleteException e) {
            response.put("error", "Job already completed");
            return ResponseEntity.status(409).body(response);

        } catch (JobRestartException | JobParametersInvalidException e) {
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
