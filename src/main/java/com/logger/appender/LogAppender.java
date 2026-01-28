package com.logger.appender;

import com.logger.api.LogEntry;

public interface LogAppender {
    void append(LogEntry entry);
}
