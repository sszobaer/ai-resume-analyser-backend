package com.airesumeanalyzer.ai_resume_analyzer_backend.Service;

import com.airesumeanalyzer.ai_resume_analyzer_backend.DTO.ResumeAnalysisResponseDto;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.JobDescription;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.Resume;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.ResumeAnalysis;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.JobDescriptionRepository;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.ResumeAnalysisRepository;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Repository.ResumeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class ResumeAnalysisService {

    private final ResumeRepository resumeRepository;
    private final JobDescriptionRepository jobRepository;
    private final ResumeAnalysisRepository analysisRepository;
    private final GeminiService geminiService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ResumeAnalysisService(ResumeRepository resumeRepository,
                                 JobDescriptionRepository jobRepository,
                                 ResumeAnalysisRepository analysisRepository,
                                 GeminiService geminiService) {
        this.resumeRepository = resumeRepository;
        this.jobRepository = jobRepository;
        this.analysisRepository = analysisRepository;
        this.geminiService = geminiService;
    }

    public ResumeAnalysisResponseDto analyze(Long resumeId, Long jobId)
            throws IOException, TikaException {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        JobDescription job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        File file = new File(resume.getFilePath());
        if (!file.exists() || file.length() == 0) {
            throw new RuntimeException("Resume file not found or empty: " + resume.getFilePath());
        }

        // Extract text using Tika
        Tika tika = new Tika();
        String resumeText = tika.parseToString(file);

        // Fallback to OCR if Tika fails
        if (resumeText.trim().isEmpty()) {
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath("C:/Program Files/Tesseract-OCR/tessdata");
            tesseract.setLanguage("eng");
            try {
                resumeText = tesseract.doOCR(file);
            } catch (TesseractException e) {
                throw new RuntimeException("OCR failed for resume: " + resume.getFilePath(), e);
            }
        }

        Map<String, Object> aiResult = geminiService.analyzeResumeVsJob(resumeText, job.getDescription());

        double score = aiResult.get("score") != null ? ((Number) aiResult.get("score")).doubleValue() : 0;
        String summary = aiResult.get("summary") != null ? aiResult.get("summary").toString() : "";

        ResumeAnalysis analysis = new ResumeAnalysis();
        analysis.setResume(resume);
        analysis.setJobDescription(job);
        analysis.setJobFitScore(score);
        analysis.setRecommendations(summary);

        ResumeAnalysis saved = analysisRepository.save(analysis);

// Build DTO
        ResumeAnalysisResponseDto dto = new ResumeAnalysisResponseDto();
        dto.setId(saved.getId());
        dto.setJobFitScore(score);
        dto.setRecommendations(summary);
        dto.setAnalyzedAt(saved.getAnalyzedAt());
        dto.setResumeId(resumeId);
        dto.setJobDescriptionId(jobId);
        dto.setJobTitle(job.getTitle());
        dto.setCompany(job.getCompany());

        return dto;

    }

    public List<ResumeAnalysis> getAllAnalyses() { return analysisRepository.findAll(); }

    public List<ResumeAnalysis> getAnalysesByResume(Long resumeId) {
        return analysisRepository.findByResumeId(resumeId);
    }

    public List<ResumeAnalysis> getAnalysesByJob(Long jobId) {
        return analysisRepository.findByJobDescriptionId(jobId);
    }
}
