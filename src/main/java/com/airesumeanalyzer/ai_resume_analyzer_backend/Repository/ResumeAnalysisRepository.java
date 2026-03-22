package com.airesumeanalyzer.ai_resume_analyzer_backend.Repository;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.ResumeAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeAnalysisRepository extends JpaRepository<ResumeAnalysis, Long> {

    // Get all analyses for a specific resume
    List<ResumeAnalysis> findByResumeId(Long resumeId);

    // Get all analyses for a specific job description
    List<ResumeAnalysis> findByJobDescriptionId(Long jobDescriptionId);
}
