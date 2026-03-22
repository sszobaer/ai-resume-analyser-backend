package com.airesumeanalyzer.ai_resume_analyzer_backend.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resume_analysis")
public class ResumeAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many analyses belong to one resume
    @ManyToOne
    @JoinColumn(name = "resume_id")
    private Resume resume;

    // Many analyses belong to one job description
    @ManyToOne
    @JoinColumn(name = "job_description_id")
    private JobDescription jobDescription;

    @Column(name = "job_fit_score")
    private Double jobFitScore;  // 0-100

    @Column(name = "skills_matched", columnDefinition = "TEXT")
    private String skillsMatched; // Comma separated or JSON array for MVP

    @Column(columnDefinition = "TEXT")
    private String recommendations;

    @Column(name = "analyzed_at")
    private LocalDateTime analyzedAt = LocalDateTime.now();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Resume getResume() { return resume; }
    public void setResume(Resume resume) { this.resume = resume; }

    public JobDescription getJobDescription() { return jobDescription; }
    public void setJobDescription(JobDescription jobDescription) { this.jobDescription = jobDescription; }

    public Double getJobFitScore() { return jobFitScore; }
    public void setJobFitScore(Double jobFitScore) { this.jobFitScore = jobFitScore; }

    public String getSkillsMatched() { return skillsMatched; }
    public void setSkillsMatched(String skillsMatched) { this.skillsMatched = skillsMatched; }

    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }

    public LocalDateTime getAnalyzedAt() { return analyzedAt; }
    public void setAnalyzedAt(LocalDateTime analyzedAt) { this.analyzedAt = analyzedAt; }
}
