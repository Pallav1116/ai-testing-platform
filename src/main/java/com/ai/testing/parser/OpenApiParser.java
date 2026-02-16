package com.ai.testing.parser;

import com.ai.testing.model.Endpoint;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.*;

public class OpenApiParser {

    public List<Endpoint> parse(String filePath) {

        List<Endpoint> list = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File(filePath));
            System.out.println(root.toPrettyString());
            JsonNode paths = root.get("paths");
            Iterator<String> pathNames = paths.fieldNames();

            while (pathNames.hasNext()) {

                String path = pathNames.next();
                JsonNode methods = paths.get(path);

                Iterator<String> methodNames = methods.fieldNames();

                while (methodNames.hasNext()) {

                    String method = methodNames.next();
                    JsonNode data = methods.get(method);

                    Endpoint ep = new Endpoint();
                    ep.setPath(path);
                    ep.setMethod(method.toUpperCase());

                    if (data.has("summary"))
                        ep.setSummary(data.get("summary").asText());

                    list.add(ep);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

