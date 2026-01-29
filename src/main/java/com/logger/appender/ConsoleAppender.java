package com.logger.appender;

import com.logger.api.LogEntry;
import com.logger.api.LogLevel;
import java.io.PrintStream;

public class ConsoleAppender implements LogAppender {
    @Override
    public void append(LogEntry entry) {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(entry.timestamp()).append("] ");
        sb.append("[").append(entry.threadName()).append("] ");
        sb.append("[").append(entry.level()).append("] ");
        sb.append(entry.loggerName()).append(" - ");
        sb.append(entry.message());

        PrintStream stream = (entry.level() == LogLevel.ERROR) ? System.err : System.out;
        stream.println(sb.toString());
    }
}
