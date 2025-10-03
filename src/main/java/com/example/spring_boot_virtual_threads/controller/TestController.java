package com.example.spring_boot_virtual_threads.controller;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {
    private static final Logger logger = LoggerFactory.getLogger(TestController.class);

    @Async("traditionalExecutor")
    @GetMapping("/traditional")
    public CompletableFuture<String> traditionalThread() {
        logger.info("Starting traditional thread request. Thread: {}", Thread.currentThread().getName());
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.completedFuture("Task interrupted");
        }
        return CompletableFuture.completedFuture(
            "Traditional thread completed. Thread: " + Thread.currentThread().getName()
        );
    }

    @Async("virtualExecutor")
    @GetMapping("/virtual")
    public CompletableFuture<String> virtualThread() {
        logger.info("Starting virtual thread request. Thread: {}", Thread.currentThread());
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.completedFuture("Task interrupted");
        }
        return CompletableFuture.completedFuture(
            "Virtual thread completed. Thread: " + Thread.currentThread()
        );
    }
}
