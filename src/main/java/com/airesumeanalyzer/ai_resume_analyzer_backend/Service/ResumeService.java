package com.airesumeanalyzer.ai_resume_analyzer_backend.Service;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.Resume;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.User;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.ResumeRepository;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.UserRepository;
import org.apache.tomcat.util.http.fileupload.InvalidFileNameException;
import org.hibernate.sql.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private  final UserService userService;

    public ResumeService(ResumeRepository resumeRepository,  UserService userService) {
        this.resumeRepository = resumeRepository;
        this.userService = userService;
    }

    public Resume uploadResume(MultipartFile file, Long userId) throws IOException {

        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.matches(".*\\.(pdf|doc|docx)$")) {
            throw new InvalidFileNameException("Only PDF/DOC/DOCX allowed", fileName);
        }

        User user = userService.getUserById(userId);

        String uploadDir = Paths.get(System.getProperty("user.home"), "resumes").toString();
        Files.createDirectories(Paths.get(uploadDir));

        String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        // save DB
        Resume resume = new Resume();
        resume.setFileName(fileName);
        resume.setFilePath(filePath);
        resume.setUser(user);

        return resumeRepository.save(resume);
    }



    public Resume getResumeById(Long id) {
        return resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found with id: " + id));
    }

    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    public List<Resume> getResumesByUserId(Long userId) {
        return resumeRepository.findByUserId(userId);
    }

    public Resume updateResume(Long id, MultipartFile file, String fileName, Long userId) throws IOException {
        Resume existingResume = resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found with id: " + id));

         //Update file if provided
        if (file != null && !file.isEmpty()) {
            String uploadDir = Paths.get(System.getProperty("user.home"), "resumes").toString();;
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            existingResume.setFileName(fileName != null ? fileName : file.getOriginalFilename());
            existingResume.setFilePath(filePath);
        }

        // Update user if provided
        if (userId != null) {
            User user = userService.getUserById(userId);
            existingResume.setUser(user);
        }

        return resumeRepository.save(existingResume);
    }


    public void deleteResume(Long id) {
        if (!resumeRepository.existsById(id)) {
            throw new RuntimeException("Resume not found with id: " + id);
        }
        resumeRepository.deleteById(id);
    }
}
