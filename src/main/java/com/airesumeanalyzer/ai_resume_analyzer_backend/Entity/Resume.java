package com.airesumeanalyzer.ai_resume_analyzer_backend.Entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt = LocalDateTime.now();

    // Many resumes belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties("resumes")
    private User user;

    // One resume can have multiple analyses
    @OneToMany(mappedBy = "resume", cascade = CascadeType.ALL)
    private List<ResumeAnalysis> analyses;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<ResumeAnalysis> getAnalyses() { return analyses; }
    public void setAnalyses(List<ResumeAnalysis> analyses) { this.analyses = analyses; }
}

