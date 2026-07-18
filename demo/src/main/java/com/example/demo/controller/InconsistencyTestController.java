package com.example.demo.controller;

import com.example.demo.service.InconsistencyTestService;
import com.example.demo.service.ReasonerInconsistencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/inconsistencies")
@RequiredArgsConstructor
public class InconsistencyTestController {

    private final InconsistencyTestService inconsistencyTestService;
    private final ReasonerInconsistencyService reasonerInconsistencyService;

    @GetMapping("/test")
    public Map<String, Object> runMapperTests() {
        return inconsistencyTestService.runAllTests();
    }

    @GetMapping("/test/reasoner")
    public Map<String, Object> runReasonerTests() {
        return reasonerInconsistencyService.detectWithReasoner();
    }

    @GetMapping("/test/all")
    public Map<String, Object> runAllTests() {
        Map<String, Object> results = new LinkedHashMap<>();

        Map<String, Object> mapperResults = inconsistencyTestService.runAllTests();

        Map<String, Object> reasonerResults = reasonerInconsistencyService.detectWithReasoner();

        results.put("timestamp", mapperResults.get("timestamp"));
        results.put("CAZ_1", reasonerResults.get("CAZ_1"));
        results.put("CAZ_2", reasonerResults.get("CAZ_2"));
        results.put("CAZ_3", reasonerResults.get("CAZ_3"));
        results.put("CAZ_4", reasonerResults.get("CAZ_4"));
        results.put("CAZ_5", mapperResults.get("CAZ_5"));
        results.put("CAZ_6", mapperResults.get("CAZ_6"));
        results.put("CAZ_7", mapperResults.get("CAZ_7"));
        results.put("CAZ_8", mapperResults.get("CAZ_8"));
        results.put("CAZ_9", mapperResults.get("CAZ_9"));
        results.put("CAZ_10", reasonerResults.get("CAZ_10"));

        return results;
    }
}
