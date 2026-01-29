package com.logger.appender;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.logger.api.LogEntry;

public class ElkAppender implements LogAppender {
    private final String url;
    private final ObjectMapper objectMapper;

    public ElkAppender(String url) {
        this.url = url;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public void append(LogEntry entry) {
        try {
            String json = objectMapper.writeValueAsString(entry);
            // Mocking HTTP POST to ELK stack
            System.out.printf("[ELK] Mocking POST to %s with payload: %s%n", url, json);
        } catch (JsonProcessingException e) {
            System.err.println("Error serializing log entry to JSON: " + e.getMessage());
        }
    }
}
