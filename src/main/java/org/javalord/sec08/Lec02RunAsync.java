package org.javalord.sec08;

import org.javalord.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Lec02RunAsync {

    private static final Logger log = LoggerFactory.getLogger(Lec02RunAsync.class);

    static void main(String[] args) {
        log.info("main starts");

        runAsync()
                .thenRun(() -> log.info("It is done"))
                        .exceptionally(e -> {
                            log.info("error -> {}", e.getMessage());
                            return null;
                        });

        log.info("main ends");

        CommonUtils.sleep(Duration.ofSeconds(3));
    }

    private static CompletableFuture<Void> runAsync() {
        log.info("slowTask starts");

        CompletableFuture<Void> cf = CompletableFuture.runAsync(() -> {
            CommonUtils.sleep(Duration.ofSeconds(2));
//            log.info("Task completed");

            throw new RuntimeException("error");
        }, Executors.newVirtualThreadPerTaskExecutor());

        log.info("slowTask ends");

        return cf;
    }
}
