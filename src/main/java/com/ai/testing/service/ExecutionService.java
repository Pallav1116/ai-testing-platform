package com.ai.testing.service;

import com.ai.testing.executor.ApiTestExecutor;
import com.ai.testing.model.Endpoint;
import com.ai.testing.model.TestResult;

import java.util.*;

public class ExecutionService {

    public List<TestResult> runTests(List<Endpoint> endpoints, String baseUrl) {

        ApiTestExecutor executor = new ApiTestExecutor();
        List<TestResult> results = new ArrayList<>();

        for (Endpoint ep : endpoints) {
            results.add(executor.execute(ep, baseUrl));
        }

        return results;
    }
}
