package com.airesumeanalyzer.ai_resume_analyzer_backend.Repository;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
    List<Resume> findByUserId(Long userId);
}
