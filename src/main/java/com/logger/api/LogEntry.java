package com.logger.api;

import java.time.Instant;

public record LogEntry(
    Instant timestamp,
    LogLevel level,
    String message,
    String threadName,
    String loggerName
) {}
