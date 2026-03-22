package com.airesumeanalyzer.ai_resume_analyzer_backend.Controller;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.JobDescription;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Service.JobDescriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-descriptions")
@CrossOrigin(origins = "http://localhost:3000")
public class JobDescriptionController {

    private final JobDescriptionService jobDescriptionService;

    public JobDescriptionController(JobDescriptionService jobDescriptionService) {
        this.jobDescriptionService = jobDescriptionService;
    }

    @PostMapping("/user/{userId}")
    public JobDescription createJobDescription(
            @PathVariable Long userId,
            @RequestBody JobDescription jobDescription) {
        return jobDescriptionService.createJobDescription(jobDescription, userId);
    }


    @GetMapping("/{id}")
    public JobDescription getJobDescription(@PathVariable Long id) {
        return jobDescriptionService.getJobDescriptionById(id);
    }

    @GetMapping
    public List<JobDescription> getAllJobDescriptions() {
        return jobDescriptionService.getAllJobDescriptions();
    }

    @GetMapping("/user/{userId}")
    public List<JobDescription> getJobDescriptionsByUser(
            @PathVariable Long userId) {
        return jobDescriptionService.getJobDescriptionsByUserId(userId);
    }

    @PutMapping("/{id}")
    public JobDescription updateJobDescription(
            @PathVariable Long id,
            @RequestBody JobDescription jobDescription) {
        return jobDescriptionService.updateJobDescription(id, jobDescription);
    }

    @DeleteMapping("/{id}")
    public void deleteJobDescription(@PathVariable Long id) {
        jobDescriptionService.deleteJobDescription(id);
    }
}
