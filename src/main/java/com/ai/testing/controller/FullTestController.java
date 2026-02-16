package com.ai.testing.controller;

import com.ai.testing.model.Endpoint;
import com.ai.testing.parser.OpenApiParser;
import com.ai.testing.service.TestGenerationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/full")
public class FullTestController {

    @GetMapping("/generate")
    public Map<String, String> generate(@RequestParam String path) {

        OpenApiParser parser = new OpenApiParser();
        List<Endpoint> endpoints = parser.parse(path);

        TestGenerationService service = new TestGenerationService();
        return service.generateTests(endpoints);
    }
}
