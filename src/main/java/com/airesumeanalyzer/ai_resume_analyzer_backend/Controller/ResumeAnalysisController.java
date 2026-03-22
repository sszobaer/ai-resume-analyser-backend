package com.airesumeanalyzer.ai_resume_analyzer_backend.Controller;

import com.airesumeanalyzer.ai_resume_analyzer_backend.DTO.AnalyzeRequest;
import com.airesumeanalyzer.ai_resume_analyzer_backend.DTO.ResumeAnalysisResponseDto;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Entity.ResumeAnalysis;
import com.airesumeanalyzer.ai_resume_analyzer_backend.Service.ResumeAnalysisService;
import org.apache.tika.exception.TikaException;
import org.springframework.web.bind.annotation.*;

        import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/analyses")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeAnalysisController {

    private final ResumeAnalysisService analysisService;

    public ResumeAnalysisController(ResumeAnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public ResumeAnalysisResponseDto analyze(@RequestBody AnalyzeRequest request)
            throws IOException, TikaException {

        return analysisService.analyze(
                request.getResumeId(),
                request.getJobId()
        );
    }



    // Get all analyses
    @GetMapping
    public List<ResumeAnalysis> getAllAnalyses() {
        return analysisService.getAllAnalyses();
    }

    // Get analyses for a specific resume
    @GetMapping("/resume/{resumeId}")
    public List<ResumeAnalysis> getByResume(@PathVariable Long resumeId) {
        return analysisService.getAnalysesByResume(resumeId);
    }

    // Get analyses for a specific job description
    @GetMapping("/job/{jobId}")
    public List<ResumeAnalysis> getByJob(@PathVariable Long jobId) {
        return analysisService.getAnalysesByJob(jobId);
    }
}

