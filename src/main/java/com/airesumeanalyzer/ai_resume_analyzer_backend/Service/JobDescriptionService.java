package com.airesumeanalyzer.ai_resume_analyzer_backend.Service;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.JobDescription;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.User;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.JobDescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobDescriptionService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final UserService userService;

    public JobDescriptionService(JobDescriptionRepository jobDescriptionRepository,
                                 UserService userService) {
        this.jobDescriptionRepository = jobDescriptionRepository;
        this.userService = userService;
    }

    public JobDescription createJobDescription(JobDescription jobDescription, Long userId) {

        User user = userService.getUserById(userId);
        jobDescription.setUser(user);

        return jobDescriptionRepository.save(jobDescription);
    }

    public JobDescription getJobDescriptionById(Long id) {
        return jobDescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("JobDescription not found with id: " + id));
    }

    public List<JobDescription> getAllJobDescriptions() {
        return jobDescriptionRepository.findAll();
    }

    public List<JobDescription> getJobDescriptionsByUserId(Long userId) {
        return jobDescriptionRepository.findByUserId(userId);
    }

    public JobDescription updateJobDescription(Long id, JobDescription jobDescription) {

        JobDescription existing = jobDescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("JobDescription not found with id: " + id));

        existing.setTitle(jobDescription.getTitle());
        existing.setCompany(jobDescription.getCompany());
        existing.setDescription(jobDescription.getDescription());

        return jobDescriptionRepository.save(existing);
    }

    public void deleteJobDescription(Long id) {

        if (!jobDescriptionRepository.existsById(id)) {
            throw new RuntimeException("JobDescription not found with id: " + id);
        }

        jobDescriptionRepository.deleteById(id);
    }
}
