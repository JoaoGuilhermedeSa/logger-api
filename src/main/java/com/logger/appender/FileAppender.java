package com.logger.appender;

import com.logger.api.LogEntry;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileAppender implements LogAppender {
    private final String filePath;

    public FileAppender(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void append(LogEntry entry) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filePath, true))) {
            StringBuilder sb = new StringBuilder();
            sb.append("[").append(entry.timestamp()).append("] ");
            sb.append("[").append(entry.threadName()).append("] ");
            sb.append("[").append(entry.level()).append("] ");
            sb.append(entry.loggerName()).append(" - ");
            sb.append(entry.message());
            
            out.println(sb.toString());
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }
}
