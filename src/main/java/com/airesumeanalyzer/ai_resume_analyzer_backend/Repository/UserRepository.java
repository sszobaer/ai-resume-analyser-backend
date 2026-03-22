package com.airesumeanalyzer.ai_resume_analyzer_backend.Repository;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}

