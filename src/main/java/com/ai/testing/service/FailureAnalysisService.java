package com.ai.testing.service;

import com.ai.testing.analyzer.FailureAnalyzer;
import com.ai.testing.model.TestResult;

import java.util.*;

public class FailureAnalysisService {

    public Map<String, String> analyzeFailures(List<TestResult> results) {

        FailureAnalyzer analyzer = new FailureAnalyzer();
        Map<String, String> report = new LinkedHashMap<>();

        for (TestResult r : results) {
            if (!r.isSuccess()) {
                report.put(r.getEndpoint(), analyzer.analyze(r));
            }
        }

        return report;
    }
}
