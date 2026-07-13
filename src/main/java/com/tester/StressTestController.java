package com.tester;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class StressTestController {

    @Autowired
    private App stressTesterService; // Spring automatically links our App service instance here

    @PostMapping("/test")
    public Map<String, Object> runTest(@RequestBody Map<String, Integer> requestData) {
        // Extract parameters safely passed from the frontend input text fields
        int testCases = requestData.getOrDefault("testCases", 100);
        int maxValue = requestData.getOrDefault("maxValue", 1000000000);

        // Run your processing engine and return the structured JSON map back to the browser
        return stressTesterService.executeStressTest(testCases, maxValue);
    }
}