package org.javalord.sec08;

import org.javalord.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class Lec01SimpleCompletableFuture {

    private static final Logger log = LoggerFactory.getLogger(Lec01SimpleCompletableFuture.class);

    static void main(String[] args) {
        log.info("main starts");

//        var cf = fastTask();
        var cf = slowTask();
        cf.thenAccept(v -> log.info("value = {}", v));

        log.info("main ends");

        CommonUtils.sleep(Duration.ofSeconds(3));
    }

    private static CompletableFuture<String> slowTask() {
        log.info("slowTask starts");
        var cf = new CompletableFuture<String>();

        Thread.ofVirtual().start(() -> {
            CommonUtils.sleep(Duration.ofSeconds(2));
            cf.complete("h1");
        });

        log.info("slowTask ends");
        return cf;
    }

    private static CompletableFuture<String> fastTask() {
        log.info("fastTask starts");
       var cf = new CompletableFuture<String>();
       cf.complete("h1");

       log.info("fastTask ends");
       return cf;
    }
}
