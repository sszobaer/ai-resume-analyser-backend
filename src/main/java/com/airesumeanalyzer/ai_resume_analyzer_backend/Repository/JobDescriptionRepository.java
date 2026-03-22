package com.airesumeanalyzer.ai_resume_analyzer_backend.Repository;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
    List<JobDescription> findByUserId(Long userId);
}
