package com.ai.testing.executor;

import com.ai.testing.model.Endpoint;
import com.ai.testing.model.TestResult;
import okhttp3.*;

public class ApiTestExecutor {

    private final OkHttpClient client = new OkHttpClient();

    public TestResult execute(Endpoint endpoint, String baseUrl) {

        TestResult result = new TestResult();
        result.setEndpoint(endpoint.getMethod() + " " + endpoint.getPath());

        try {

            String url = baseUrl + endpoint.getPath();

            Request request = new Request.Builder()
                    .url(url)
                    .method(endpoint.getMethod(), null)
                    .build();

            long start = System.currentTimeMillis();

            Response response = client.newCall(request).execute();

            long time = System.currentTimeMillis() - start;

            result.setStatusCode(response.code());
            result.setResponseTime(time);
            result.setSuccess(response.isSuccessful());

        } catch (Exception e) {
            result.setSuccess(false);
        }

        return result;
    }
}
