package com.airesumeanalyzer.ai_resume_analyzer_backend.Controller;

import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.Resume;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Service.ResumeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Resume> uploadResume(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId) throws IOException {

        Resume savedResume = resumeService.uploadResume(file, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedResume);
    }


    @GetMapping("/{id}")
    public Resume getResume(@PathVariable Long id) {
        return resumeService.getResumeById(id);
    }

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeService.getAllResumes();
    }

    @GetMapping("/user/{userId}")
    public List<Resume> getResumesByUser(@PathVariable Long userId) {
        return resumeService.getResumesByUserId(userId);
    }


    @PutMapping("/{id}")
    public Resume updateResume(
            @PathVariable Long id,
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "fileName", required = false) String fileName,
            @RequestParam(value = "userId", required = false) Long userId
    ) throws IOException {
        return resumeService.updateResume(id, file, fileName, userId);
    }


    @DeleteMapping("/{id}")
    public void deleteResume(@PathVariable Long id) {
        resumeService.deleteResume(id);
    }
}
