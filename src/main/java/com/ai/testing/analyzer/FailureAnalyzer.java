package com.ai.testing.analyzer;

import com.ai.testing.model.TestResult;
import dev.langchain4j.model.ollama.OllamaChatModel;

public class FailureAnalyzer {

    private final OllamaChatModel model;

    public FailureAnalyzer() {
        model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3")
                .build();
    }

    public String analyze(TestResult result) {

        String prompt = """
                You are a senior QA engineer.

                Analyze this failed API test.

                Endpoint: %s
                Status Code: %d
                Response Time: %d ms

                Explain:
                - why it failed
                - possible causes
                - suggested fix
                """.formatted(
                result.getEndpoint(),
                result.getStatusCode(),
                result.getResponseTime()
        );

        return model.generate(prompt);
    }
}
