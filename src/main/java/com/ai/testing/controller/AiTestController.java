package com.ai.testing.controller;

import com.ai.testing.ai.TestGeneratorAI;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiTestController {

    @GetMapping("/generate")
    public String generate(
            @RequestParam String endpoint,
            @RequestParam String method
    ) {

        TestGeneratorAI ai = new TestGeneratorAI();
        return ai.generateTests(endpoint, method);
    }
}
