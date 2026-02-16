package com.ai.testing.ai;

import dev.langchain4j.model.ollama.OllamaChatModel;

public class TestGeneratorAI {

    private final OllamaChatModel model;

    public TestGeneratorAI() {
        model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3")
                .build();
    }

    public String generateTests(String endpoint, String method) {

        String prompt = """
                You are a senior QA engineer.

                Generate test cases for:

                Endpoint: %s
                Method: %s

                Include:
                - functional tests
                - negative tests
                - edge cases
                - security tests
                """.formatted(endpoint, method);

        return model.generate(prompt);
    }
}
