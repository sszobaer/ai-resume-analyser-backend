package com.airesumeanalyzer.ai_resume_analyzer_backend.DTO;

import java.time.LocalDateTime;

public class ResumeAnalysisResponseDto {

    private Long id;
    private Double jobFitScore;
    private String skillsMatched;
    private String recommendations;
    private LocalDateTime analyzedAt;

    private Long resumeId;
    private Long jobDescriptionId;
    private String jobTitle;
    private String company;

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getJobFitScore() {
        return jobFitScore;
    }

    public void setJobFitScore(Double jobFitScore) {
        this.jobFitScore = jobFitScore;
    }

    public String getSkillsMatched() {
        return skillsMatched;
    }

    public void setSkillsMatched(String skillsMatched) {
        this.skillsMatched = skillsMatched;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    public LocalDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(LocalDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }

    public Long getResumeId() {
        return resumeId;
    }

    public void setResumeId(Long resumeId) {
        this.resumeId = resumeId;
    }

    public Long getJobDescriptionId() {
        return jobDescriptionId;
    }

    public void setJobDescriptionId(Long jobDescriptionId) {
        this.jobDescriptionId = jobDescriptionId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}

