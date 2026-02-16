package com.ai.testing.controller;

import com.ai.testing.model.Endpoint;
import com.ai.testing.model.TestResult;
import com.ai.testing.parser.OpenApiParser;
import com.ai.testing.service.ExecutionService;
import com.ai.testing.service.FailureAnalysisService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analyze")
public class AnalysisController {

    @GetMapping
    public Map<String, String> analyze(
            @RequestParam String path,
            @RequestParam String baseUrl
    ) {

        OpenApiParser parser = new OpenApiParser();
        List<Endpoint> endpoints = parser.parse(path);

        ExecutionService exec = new ExecutionService();
        List<TestResult> results = exec.runTests(endpoints, baseUrl);

        FailureAnalysisService service = new FailureAnalysisService();
        return service.analyzeFailures(results);
    }
}
