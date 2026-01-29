package com.logger.core;

import com.logger.api.LogEntry;
import com.logger.appender.LogAppender;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class AsynchronousLogDispatcher implements LogDispatcher {
    private final List<LogAppender> appenders = new CopyOnWriteArrayList<>();
    private final BlockingQueue<LogEntry> queue;
    private final Thread worker;
    private final AtomicBoolean running = new AtomicBoolean(true);

    public AsynchronousLogDispatcher(int queueCapacity) {
        this.queue = new LinkedBlockingQueue<>(queueCapacity);
        this.worker = new Thread(this::processQueue, "Async-Log-Dispatcher");
        this.worker.setDaemon(true);
        this.worker.start();
    }

    @Override
    public void addAppender(LogAppender appender) {
        appenders.add(appender);
    }

    @Override
    public void dispatch(LogEntry entry) {
        if (!queue.offer(entry)) {
            //TODO review alternatives to prevent losing logs
            System.err.println("Async logger queue full! Dropping log entry.");
        }
    }

    private void processQueue() {
        while (running.get()) {
            try {
                LogEntry entry = queue.take();
                for (LogAppender appender : appenders) {
                    try {
                        appender.append(entry);
                    } catch (Exception e) {
                        System.err.printf("Appender %s failed: %s%n", appender.getClass().getSimpleName(), e.getMessage());
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void stop() {
        running.set(false);
        worker.interrupt();
    }
}
