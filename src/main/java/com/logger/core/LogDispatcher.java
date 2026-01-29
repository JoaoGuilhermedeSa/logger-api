package com.logger.core;

import com.logger.api.LogEntry;
import com.logger.appender.LogAppender;

public interface LogDispatcher {
    void addAppender(LogAppender appender);
    void dispatch(LogEntry entry);
}
