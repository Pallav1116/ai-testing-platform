package com.ai.testing.controller;

import com.ai.testing.model.Endpoint;
import com.ai.testing.parser.OpenApiParser;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spec")
public class SpecController {

    @GetMapping("/parse")
    public List<Endpoint> parse(@RequestParam String path) {

        OpenApiParser parser = new OpenApiParser();
        return parser.parse(path);
    }
}

