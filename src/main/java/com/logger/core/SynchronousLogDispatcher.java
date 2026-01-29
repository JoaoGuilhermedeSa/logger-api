package com.logger.core;

import com.logger.api.LogEntry;
import com.logger.appender.LogAppender;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SynchronousLogDispatcher implements LogDispatcher {
    private final List<LogAppender> appenders = new CopyOnWriteArrayList<>();

    @Override
    public void addAppender(LogAppender appender) {
        appenders.add(appender);
    }

    @Override
    public void dispatch(LogEntry entry) {
        for (LogAppender appender : appenders) {
            try {
                appender.append(entry);
            } catch (Exception e) {
                System.err.printf("Appender %s failed: %s%n", appender.getClass().getSimpleName(), e.getMessage());
            }
        }
    }
}
