package com.ai.testing.service;

import com.ai.testing.ai.TestGeneratorAI;
import com.ai.testing.model.Endpoint;

import java.util.*;

public class TestGenerationService {

    public Map<String, String> generateTests(List<Endpoint> endpoints) {

        TestGeneratorAI ai = new TestGeneratorAI();
        Map<String, String> results = new LinkedHashMap<>();

        for (Endpoint ep : endpoints) {

            String key = ep.getMethod() + " " + ep.getPath();

            String tests = ai.generateTests(ep.getPath(), ep.getMethod());

            results.put(key, tests);
        }

        return results;
    }
}
