package com.ai.testing.controller;

import com.ai.testing.model.Endpoint;
import com.ai.testing.model.TestResult;
import com.ai.testing.parser.OpenApiParser;
import com.ai.testing.service.ExecutionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/run")
public class ExecuteController {

    @GetMapping
    public List<TestResult> run(
            @RequestParam String path,
            @RequestParam String baseUrl
    ) {

        OpenApiParser parser = new OpenApiParser();
        List<Endpoint> endpoints = parser.parse(path);

        ExecutionService service = new ExecutionService();
        return service.runTests(endpoints, baseUrl);
    }
}
