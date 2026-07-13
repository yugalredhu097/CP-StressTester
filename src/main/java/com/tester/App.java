package com.tester;

import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;
import org.apache.commons.exec.PumpStreamHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@SpringBootApplication
@Service // This tells Spring that this class contains our core reusable business logic
public class App {

    public static void main(String[] args) {
        // Leave main purely for launching the web application container
        SpringApplication.run(App.class, args);
    }

    // We change this to return a Map (JSON object) instead of printing to console
    public Map<String, Object> executeStressTest(int maxTestCases, int maxValue) {
        Map<String, Object> response = new HashMap<>();
        
        String brutePath = "./brute.exe";
        String optimizedPath = "./optimized.exe";
        Random random = new Random();

        for (int i = 1; i <= maxTestCases; i++) {
            // Note: You can update your generator later to utilize the frontend's 'maxValue' parameter!
            String inputData = generateTestCase(random);

            try {
                String outBrute = runBinary(brutePath, inputData);
                String outOptimized = runBinary(optimizedPath, inputData);

                if (!outBrute.trim().equals(outOptimized.trim())) {
                    response.put("status", "failed");
                    response.put("caseNumber", i);
                    response.put("input", inputData);
                    response.put("expected", outBrute);
                    response.put("found", outOptimized);
                    return response;
                }

            } catch (Exception e) {
                response.put("status", "error");
                response.put("message", "Execution failed: " + e.getMessage() + 
                             ". Make sure brute.exe and optimized.exe exist in the project root!");
                return response;
            }
        }

        response.put("status", "success");
        return response;
    }

    private String generateTestCase(Random rand) {
        StringBuilder sb = new StringBuilder();
        int n = rand.nextInt(10) + 1; // Array size 1 to 10
        sb.append(n).append("\n");
        for (int i = 0; i < n; i++) {
            sb.append(rand.nextInt(1000000000)).append(" ");
        }
        return sb.toString();
    }

    private String runBinary(String binaryPath, String inputData) throws IOException {
        CommandLine cmdLine = CommandLine.parse(binaryPath);
        DefaultExecutor executor = new DefaultExecutor();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ByteArrayInputStream inputStream = new ByteArrayInputStream(inputData.getBytes());

        PumpStreamHandler streamHandler = new PumpStreamHandler(outputStream, System.err, inputStream);
        executor.setStreamHandler(streamHandler);

        executor.execute(cmdLine);
        return outputStream.toString();
    }
}