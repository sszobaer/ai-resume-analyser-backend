package com.airesumeanalyzer.ai_resume_analyzer_backend.DTO;

public class AnalyzeRequest {
    private Long resumeId;
    private Long jobId;

    // Getters and setters
    public Long getResumeId() { return resumeId; }
    public void setResumeId(Long resumeId) { this.resumeId = resumeId; }

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
}

